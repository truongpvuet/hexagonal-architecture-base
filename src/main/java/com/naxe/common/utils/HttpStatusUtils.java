package com.naxe.common.utils;

import org.springframework.http.HttpStatus;

public class HttpStatusUtils {

    private HttpStatusUtils() {
    }

    public static HttpStatus getHttpStatus(int code) {
        HttpStatus status = null;
        try {
            int firstThreeDigits = Integer.parseInt(String.valueOf(code).substring(0, 3));
            status = HttpStatus.valueOf(firstThreeDigits);
        } catch (Exception ignored) {
        }
        return status;
    }
}