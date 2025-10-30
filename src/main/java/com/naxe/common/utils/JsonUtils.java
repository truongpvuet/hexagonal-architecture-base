package com.naxe.common.utils;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.SneakyThrows;

public class JsonUtils {

    public static <T> T getGenericObject(Object input, Class<T> clazz) {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        objectMapper.enable(DeserializationFeature.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT);
        return objectMapper.convertValue(input, clazz);
    }

    public static String convertObjectToString(Object obj) {
        try {
            return objToStr(new ObjectMapper(), obj);
        } catch (Exception e) {
            return "{\"error\": \"Error in converting object to string\"}";
        }
    }

    public static String objToStr(ObjectMapper objectMapper, Object obj) {
        try {
            return objectMapper.writeValueAsString(obj);
        } catch (Exception e) {
            return obj.toString();
        }
    }

    @SneakyThrows
    public static <T> T readObject(String input, Class<T> clazz) {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        return objectMapper.readValue(input, clazz);
    }

    public static String toJsonStringMask(Object obj) {
        return StringUtils.redact(JsonUtils.convertObjectToString(obj));
    }

    public static String toJsonStrMask(Object obj) {
        try {
            return StringUtils.redact(JsonUtils.convertObjectToString(obj));
        } catch (Exception e) {
            return null;
        }
    }

    public static Object toObject(String str) {
        try {
            return readObject(str, Object.class);
        } catch (Exception e) {
            return str;
        }
    }

    private static JsonUtils singleton;

    private final ObjectMapper om;

    private JsonUtils() {
        om = new ObjectMapper();
        om.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        // cause by: Java 8 date/time type 'java.time.Instant' not supported by default
        // solution: jackson-datatype-jsr310 and register module
        om.registerModule(new JavaTimeModule());
    }

    public static JsonUtils getInstance() {
        if (singleton == null) {
            singleton = new JsonUtils();
        }
        return singleton;
    }

    public ObjectMapper getObjectMapper() {
        return om;
    }

    public static String objToStr(Object obj) {
        try {
            if (obj == null) {
                return null;
            }
            return getInstance().getObjectMapper().writeValueAsString(obj);
        } catch (Exception ex) {
            return obj.toString();
        }
    }
}