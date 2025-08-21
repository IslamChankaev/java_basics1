package com.skillbox.redisdemo;

import org.redisson.Redisson;
import org.redisson.api.RedissonClient;
import org.redisson.config.Config;

public class RedisManager {

    private RedissonClient redissonClient;

    public RedisManager() {
        Config config = new Config();
        config.useSingleServer().setAddress("redis://127.0.0.1:6379");
        this.redissonClient = Redisson.create(config);
    }

    public RedissonClient getRedissonClient() {
        return redissonClient;
    }

    public void shutdown() {
        if (redissonClient != null) {
            redissonClient.shutdown();
        }
    }

    public void close() {
        shutdown();
    }
}
