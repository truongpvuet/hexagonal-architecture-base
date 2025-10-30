package com.naxe.config.cache.redis;

import lombok.extern.slf4j.Slf4j;
import org.redisson.Redisson;
import org.redisson.api.RedissonClient;
import org.redisson.config.Config;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.connection.RedisStandaloneConfiguration;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.util.ObjectUtils;

import java.util.List;
import java.util.stream.Collectors;

@Configuration
@Slf4j
public class RedisConfig {

    @Value("${spring.redis.cluster.nodes:#{null}}")
    private List<String> nodes;

    @Value("${spring.redis.cluster.max-redirects:#{null}}")
    private String maxRedirects;

    @Value("${spring.redis.host:#{null}}")
    private String redisHost;

    @Value("${spring.redis.port:#{null}}")
    private String redisPort;

    @Value("${spring.redis.password:#{null}}")
    private String redisPassword;

    @Value("${spring.redis.max.idle:#{null}}")
    private String redisMaxIdle;

    @Value("${spring.redis.min.idle:#{null}}")
    private String redisMinIdle;

    @Value("${spring.redis.max.total:#{null}}")
    private String redisMaxTotal;

    @Value("${spring.redis.max.wait.milis:#{null}}")
    private String redisMaxWaitMilis;

    @Value("${spring.redis.redissonSSL:#{null}}")
    private String redissonSSL;

    @Bean
    public RedisConnectionFactory connectionFactory() {
        RedisStandaloneConfiguration redisStandaloneConfiguration =
            new RedisStandaloneConfiguration(redisHost, Integer.parseInt(redisPort));
        return new LettuceConnectionFactory(redisStandaloneConfiguration);
    }

    @Bean
    public RedisTemplate<String, Object> redisTemplate() {
        RedisTemplate<String, Object> template = new RedisTemplate<>();
        template.setConnectionFactory(connectionFactory());
        return template;
    }

    @Bean
    public RedissonClient redissonClient() {
        try {
            String passWord = !ObjectUtils.isEmpty(redisPassword) ? redisPassword : null;
            Config config = new Config();
            if (!ObjectUtils.isEmpty(nodes)) {
                List<String> nodeStrings = nodes.stream().map(node -> redissonSSL + node).collect(Collectors.toList());
                config.useClusterServers().setPassword(null)
                    .addNodeAddress(nodeStrings.get(0))
                    .addNodeAddress(nodeStrings.get(1))
                    .addNodeAddress(nodeStrings.get(2));

            } else {
                config.useSingleServer()
//                    .setPassword(passWord)
//                    .setConnectionPoolSize(Integer.parseInt(redisMaxTotal))
                    .setAddress(String.format("%s%s:%s", redissonSSL, redisHost, redisPort));
            }
            RedissonClient redisson = Redisson.create(config);
            log.info("Redisson init success");
            return redisson;
        } catch (Exception e) {
            log.error("Redisson init error: {}", e.getMessage(), e);
            return null;
        }
    }
}
