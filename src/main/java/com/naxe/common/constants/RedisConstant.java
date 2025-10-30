package com.naxe.common.constants;

import lombok.AllArgsConstructor;
import lombok.Getter;

public class RedisConstant {

    private RedisConstant() {
    }

    @AllArgsConstructor
    @Getter
    public enum RedisKey {

        LOCK_THREAD_GET_RECONCILE_BY_SFTP("GET_RECONCILE_BY_SFTP_%s", 60000L, 70000L),
        ;

        private final String key;

        private final Long timeToLive;

        private final Long tryLockTime;
    }
}