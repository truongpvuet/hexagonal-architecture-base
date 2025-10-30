package com.naxe.common.utils;

import org.apache.commons.lang3.StringUtils;

import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Map;

public class UriUtils {

    private UriUtils() {
    }

    public static Map<String, String> getQueryParams(String queryString) {
        Map<String, String> queryParams = new HashMap<>();

        if (!StringUtils.isBlank(queryString)) {
            String[] pairs = queryString.split("&");
            for (String pair : pairs) {
                String[] keyValue = pair.split("=");
                if (keyValue.length > 1) {
                    String key = decode(keyValue[0]);
                    String value = decode(keyValue[1]);
                    queryParams.put(key, value);
                } else {
                    // Handle case with no value
                    queryParams.put(decode(keyValue[0]), null);
                }
            }
        }

        return queryParams;
    }

    private static String decode(String value) {
        try {
            return URLDecoder.decode(value, "UTF-8");
        } catch (Exception e) {
            return value;
        }
    }
}