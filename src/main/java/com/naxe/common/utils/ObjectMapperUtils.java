package com.naxe.common.utils;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;

@FieldDefaults(level = AccessLevel.PRIVATE)
public class ObjectMapperUtils {

    final ObjectMapper om;

    static ObjectMapperUtils instance;

    public static final String FORMAT_YYYY_MM_DD_TIME_DASH_WITH_T = "yyyy-MM-dd'T'HH:mm:ss";

    private ObjectMapperUtils() {
        om = new ObjectMapper();
        om.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        om.registerModule(createJavaTimeModule());
        om.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        om.disable(SerializationFeature.FAIL_ON_EMPTY_BEANS);
    }

    private JavaTimeModule createJavaTimeModule() {
        JavaTimeModule module = new JavaTimeModule();

        // Tạo DateTimeFormatter hỗ trợ nano giây linh hoạt
        DateTimeFormatter formatter = new DateTimeFormatterBuilder()
            .appendPattern(FORMAT_YYYY_MM_DD_TIME_DASH_WITH_T)
            .appendFraction(java.time.temporal.ChronoField.NANO_OF_SECOND, 0, 9, true)
            .toFormatter();

        // Đăng ký serializer và deserializer
        module.addSerializer(LocalDateTime.class, new LocalDateTimeSerializer());
        module.addDeserializer(LocalDateTime.class, new LocalDateTimeDeserializer(formatter));

        return module;
    }

    public static ObjectMapperUtils getInstance() {
        if (instance == null) {
            instance = new ObjectMapperUtils();
        }
        return instance;
    }

    public static ObjectMapper getMapper() {
        return getInstance().om;
    }

    public static String objToStr(Object obj) {
        try {
            return getInstance().om.writeValueAsString(obj);
        } catch (Exception e) {
            return obj.toString();
        }
    }

    static class LocalDateTimeSerializer extends JsonSerializer<LocalDateTime> {

        private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern(FORMAT_YYYY_MM_DD_TIME_DASH_WITH_T);

        @Override
        public void serialize(LocalDateTime localDateTime, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
            jsonGenerator.writeString(localDateTime.format(FORMATTER));
        }
    }

    static class LocalDateTimeDeSerializer extends JsonDeserializer<LocalDateTime> {

        private static final DateTimeFormatter FORMATTER = new DateTimeFormatterBuilder()
            .appendPattern(FORMAT_YYYY_MM_DD_TIME_DASH_WITH_T)
            .appendFraction(java.time.temporal.ChronoField.NANO_OF_SECOND, 0, 9, true)
            .toFormatter();

        @Override
        public LocalDateTime deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            String dateString = jsonParser.getValueAsString();
            try {
                return LocalDateTime.parse(dateString, FORMATTER);
            } catch (Exception e) {
                throw new IOException("Failed to parse LocalDateTime from: " + dateString, e);
            }
        }
    }
}