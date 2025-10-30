package com.naxe.common.utils;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

@Slf4j
public class DateUtils {

    public static final String TIME_ZONE_VN = "Asia/Ho_Chi_Minh";

    public static final String ISO_DATE_TIME_FORMAT_PATTERN = "yyyy-MM-dd HH:mm:ss";

    public static final String ISO_DATE_FORMAT_PATTERN = "yyyy-MM-dd";

    public static final String DATE_FORMAT_DD_MM_YYYY = "dd-MM-yyyy";

    public static final String DATE_FORMAT_PATTERN_YYYYMMDD = "yyyyMMdd";

    public static final String TIME_FORMAT_PATTERN_HH_MM_SS = "HH:mm:ss";

    private DateUtils() {
    }

    private static final DateTimeFormatter formatter = DateTimeFormatter.ISO_OFFSET_DATE_TIME;

    public static LocalDateTime formatDateTime(String dateStr, String formatStr) {
        if (ObjectUtils.isEmpty(dateStr)) {
            return null;
        }
        try {
            // Parse the input string
            DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern(formatStr);
            return LocalDateTime.parse(dateStr, inputFormatter);
        } catch (Exception e) {
            log.error("[formatDateTime]__Exception >>> {}", e.getMessage());
            return null;
        }
    }

    public static String dateTimeToStr(LocalDateTime date, String format) {
        try {
            if (Objects.isNull(date) || StringUtils.isBlank(format)) {
                return null;
            }
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
            return date.format(formatter);
        } catch (Exception ex) {
            log.error("[dateTimeToStr]__Exception >>> {}", ex.getMessage());
            return null;
        }
    }

    public static String dateToStr(LocalDate date, String format) {
        try {
            if (Objects.isNull(date) || StringUtils.isBlank(format)) {
                return null;
            }
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
            return date.format(formatter);
        } catch (Exception ex) {
            log.error("[dateToStr]__Exception >>> {}", ex.getMessage());
            return null;
        }
    }

    public static LocalTime stringToTime(String timeString, String format) {
        try {
            if (Objects.isNull(timeString) || StringUtils.isBlank(format)) {
                return null;
            }
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
            return LocalTime.parse(timeString, formatter);
        } catch (Exception ex) {
            log.error("[stringToTime]__Exception >>> {}", ex.getMessage());
            return null;
        }
    }
}