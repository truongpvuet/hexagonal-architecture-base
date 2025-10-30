package com.naxe.common.utils;

import java.util.List;

public class RequestUtils {

    private RequestUtils() {
    }

    public static boolean checkNonMatchUrls(List<String> checkUrls, String currentUrl) {
        for (String url : checkUrls) {
            if (currentUrl.endsWith(url)) {
                return false;
            }
        }
        return true;
    }

    public static boolean checkMatchUrls(List<String> checkUrls, String currentUrl) {
        return !checkNonMatchUrls(checkUrls, currentUrl);
    }
}