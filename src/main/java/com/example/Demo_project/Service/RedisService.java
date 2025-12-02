package com.example.Demo_project.Service;


import com.example.Demo_project.Model.RedisModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

import org.springframework.stereotype.Service;

@Service
public class RedisService {

    private final RedisTemplate<String, RedisModel> redisTemplate;

    public RedisService(RedisTemplate<String, RedisModel> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    // CREATE or REPLACE
    public void save(String key, RedisModel model) {
        redisTemplate.opsForValue().set(key, model);
    }

    // READ
    public RedisModel get(String key) {
        return redisTemplate.opsForValue().get(key);
    }

    // UPDATE (partial update)
    public RedisModel update(String key, RedisModel newData) {

        RedisModel existing = get(key);
        if (existing == null) {
            return null;
        }

        // Update fields only if provided
        if (newData.getStatus() != null)
            existing.setStatus(newData.getStatus());

        if (newData.getRegion() != null)
            existing.setRegion(newData.getRegion());

        if (newData.getTimestamp() != null)
            existing.setTimestamp(newData.getTimestamp());

        save(key, existing);
        return existing;
    }

    // DELETE
    public void delete(String key) {
        redisTemplate.delete(key);
    }
}


