package com.naxe.config.cache.local;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.interceptor.KeyGenerator;
import org.springframework.util.StringUtils;

import java.lang.reflect.Method;

@Slf4j
public class CustomKeyGenerator implements KeyGenerator {

    @Override
    public Object generate(Object target, Method method, Object... params) {
        String key = target.getClass().getSimpleName()
            + "_"
            + method.getName()
            + "_"
            + StringUtils.arrayToDelimitedString(params, "_");

        log.info("[CustomKeyGenerator], KeyRaw: {}", key);
        // long keyHash = NumberUtils.genAutoId(key);
        long keyHash = 12345L;
        log.info("[CustomKeyGenerator], KeyRaw: {}, KeyHash: {}", key, keyHash);
        return keyHash;
    }
}