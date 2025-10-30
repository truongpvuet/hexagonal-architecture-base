package com.naxe.domain.port;

import org.redisson.api.RLock;

import java.util.Map;
import java.util.concurrent.TimeUnit;

public interface RedisRepository<K, V> {

    V get(K key);

    V insert(K key, V value, Long ttl);

    V insert(K key, V value, Long ttl, TimeUnit unit);

    V update(K key, V value, Long ttl);

    V delete(K key);

    Long getExpire(K key);

    RLock getLockByKey(String key);

    RLock getLockByKey(String key, Integer waitTime, Integer leaseTime);

    RLock getLockByKey(String key, Long waitTime, Long leaseTime);

    RLock getLockByKey(String key, Long leaseTime);

    void unLock(RLock lock, String key);

    Map<K, V> getDataWithPrefix(K pattern);

    boolean isRedisAlive();
}
