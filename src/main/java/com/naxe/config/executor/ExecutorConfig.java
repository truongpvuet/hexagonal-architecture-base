package com.naxe.config.executor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

@Configuration
public class ExecutorConfig {

    @Value("${thread.executor.concurrency}")
    private String threadExecutorConcurrency;


    @Bean("cacheThreadPool")
    public Executor getExecutor() {
        return Executors.newCachedThreadPool();
    }

    @Bean("fixThreadPool")
    public Executor getExecutorFixPool() {
        return Executors.newFixedThreadPool(Integer.parseInt(threadExecutorConcurrency));
    }

    @Bean("extraDataThreadPool")
    public Executor getExtraDataThreadPool() {
        return Executors.newFixedThreadPool(Integer.parseInt(threadExecutorConcurrency));
    }

    @Bean
    public Executor taskExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(Integer.parseInt(threadExecutorConcurrency));
        executor.setMaxPoolSize(Integer.parseInt(threadExecutorConcurrency));
        executor.setQueueCapacity(Integer.parseInt(threadExecutorConcurrency) * 20);
        executor.setThreadNamePrefix("Push notification async ");
        executor.initialize();
        return executor;
    }
}