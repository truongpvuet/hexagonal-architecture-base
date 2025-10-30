package com.naxe.config.cache.redis;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import net.logstash.logback.encoder.org.apache.commons.lang3.ObjectUtils;
import org.redisson.api.RLock;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@SuperBuilder
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class DistributedLock {

    @JsonIgnore
    private RLock lock;

    private String key;

    private Long waitTime;

    private Long leaseTime;

    @Override
    public String toString() {
        return String.format("DistributedLock{key='%s', waitTime=%d, leaseTime=%d, isLockNull=%s}", key, waitTime, leaseTime,
            ObjectUtils.isEmpty(lock));
    }
}
