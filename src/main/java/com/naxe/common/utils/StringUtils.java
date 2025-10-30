package com.naxe.common.utils;

import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import net.logstash.logback.encoder.org.apache.commons.lang3.ObjectUtils;
import org.springframework.lang.NonNull;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.text.Normalizer;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Slf4j
public class StringUtils extends org.apache.commons.lang3.StringUtils {

    private static final String REGEX_FILTER_KEY =
        "[ : ]+((?=\\[)\\[[^]]*\\]|(?=\\{)\\{[^\\}]*\\}|\\\"[^\"]*\\\"|(\\d+(\\.\\d+)?)|\\\\\\\"[^\"]*\\\\\\\")";

    private static final String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

    private static final Random random = new Random();

    static List<String> redactKeys = Collections.unmodifiableList(Arrays.asList(
        "api_key", "api_secret", "otp", "pin", "access_token", "full_name", "phone_number", "email",
        "full_name_edit_counter", "mobile_number", "email_address", "email_preference", "authorization",
        "verified_token", "customer_phone_number", "x-api-secret", "x-api-key", "Authorization",
        "public_key", "private_key", "x-public-key", "x-private-key", "newrelic", "otp",
        "checksum", "refresh_token", "password", "client_secret", "card", "napas_password", "napas_client_secret",
        "card_number", "account_number", "phone_number", "id_no"
    ));

    private StringUtils() {
    }

    @SneakyThrows
    public static String getMd5Hash(String string) {
        MessageDigest md = MessageDigest.getInstance("MD5");
        byte[] hashBytes = md.digest(string.getBytes(StandardCharsets.UTF_8));
        StringBuilder sb = new StringBuilder();
        for (byte b : hashBytes) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }


    public static String redact(@NonNull String string) {
        // Handle for: {"a": "b"} -> {"a", "******"}
        string = maskString(string, "\"%s\"%s", "\"**********\"");

        // Handle for: {"c": "{\"a\": \"b\"}"} -> {"c": "{\"a\": \"******\"}"}
        string = maskString(string, "\\\\\"%s\\\\\"%s", "\\\"**********\\\"");

        // Return response
        return string;
    }

    public static String maskString(@NonNull String string, @NonNull String format, @NonNull String stringReplace) {
        try {
            for (String key : redactKeys) {
                Matcher matcher = Pattern.compile(String.format(format, key, REGEX_FILTER_KEY)).matcher(string);
                if (matcher.find() && matcher.group(1) != null) {
                    String group = matcher.group(1);
                    if (!ObjectUtils.isEmpty(group.trim()) && !"\"\"".equals(group)) {
                        string = string.replace(group, stringReplace);
                    }
                }
            }
            return string;
        } catch (Exception e) {
            return string;
        }
    }

    public static String removeDiacriticsAndSpecialChars(String input) {
        if (ObjectUtils.isEmpty(input)) {
            return "";
        }
        String normalized = Normalizer.normalize(input, Normalizer.Form.NFD);
        Pattern diacriticsPattern = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");
        String withoutDiacritics = diacriticsPattern.matcher(normalized).replaceAll("");
        return withoutDiacritics.replaceAll("[^\\p{L}\\p{Z}0-9]", "");
    }

    public static String generateRandomString(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("Độ dài phải lớn hơn 0");
        }

        StringBuilder randomString = new StringBuilder(n);

        for (int i = 0; i < n; i++) {
            int randomIndex = random.nextInt(characters.length());
            char randomChar = characters.charAt(randomIndex);
            randomString.append(randomChar);
        }

        return randomString.toString();
    }

    public static boolean isStringEqual(String str1, String str2) {
        if (str1 == null || str2 == null) {
            return false;
        }

        if (str1.trim().equals(str2.trim())) {
            return true;
        }

        return false;
    }

    public static String redact(@NonNull Object object) {
        try {
            String str = JsonUtils.convertObjectToString(object);
            return redact(str);
        } catch (Exception e) {
            return object.toString();
        }
    }

    public static String getId() {
        return UUID.randomUUID().toString().replace("-", "");
    }

    public static String removeAccents(String input) {
        String temp = Normalizer.normalize(input, Normalizer.Form.NFD);
        Pattern pattern = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");
        return pattern.matcher(temp).replaceAll("").replaceAll("đ", "d").replaceAll("Đ", "D");
    }

    public static String maskString(String a, int m, int n) {
        try {
            int length = a.length();

            if (m < 0 || n < 0 || m + n > length) {
                throw new IllegalArgumentException("Giá trị m và n không hợp lệ.");
            }

            String start = a.substring(0, m);
            String middle = "x".repeat(length - m - n);
            String end = a.substring(length - n);

            return start + middle + end;
        } catch (Exception e) {
            log.error("[MaskString], Exception:", e);
            return null;
        }
    }

    public static String maskString(String input) {
        //
        String res = maskString(input, 6, 4);
        if (res != null) {
            return res;
        }

        //
        for (int i = 4; i >= 1; i--) {
            res = maskString(input, i, i);
            if (res != null) {
                return res;
            }
        }

        //
        return null;
    }

    public static boolean isMatchPattern(String input, String pattern) {
        if (ObjectUtils.isEmpty(input) || ObjectUtils.isEmpty(pattern)) {
            return false;
        }
        Pattern pt = Pattern.compile(pattern);
        Matcher m = pt.matcher(input);
        return m.matches();
    }
}