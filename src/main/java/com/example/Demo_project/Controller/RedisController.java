package com.example.Demo_project.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.*;
import redis.clients.jedis.Jedis;

@RestController
@RequestMapping("/api/redis")
public class RedisController {


    public Jedis getConnection(String env) {
        if (!env.equals("localhost")) {
//        String stgHost = "stg-raised-bridge-beyond-credentials-ent.eastus.redisenterprise.cache.azure.net";
//        int stgPort = 10000;
//        String token = "8KANGmjpqBF0HvjywfNkgttNS0VLHH31jAzCaCGZkj8";
//        Jedis jedis = new Jedis(stgHost, stgPort, true);
//        jedis.auth(token);
//        return jedis;
            return null;
    }   else {
        Jedis jedis = new Jedis("localhost", 6379);
        return jedis;
        }
    }


    @PostMapping("/set")
    public String save(@RequestParam String key, @RequestBody String value) {

        Jedis jedis = getConnection("localhost");
        jedis.set(key, value);
        jedis.close();
        return "Saved";
    }


    @PutMapping("/update")
    public String update(@RequestParam String key, @RequestBody String value) {

        Jedis jedis = getConnection("localhost");
        jedis.set(key, value);
        jedis.close();
        return "Updated";
    }

    @GetMapping("/get")
    public String getValue(@RequestParam String key) {
        Jedis jedis = null;
        try {
            jedis = getConnection("localhost");
            return getConnection("localhost").get(key);
        } finally {
            if(jedis!= null){
                jedis.close();
            }
        }
    }


    @DeleteMapping("/delete")
    public String deleteKey(@RequestParam String key) {
        getConnection("localhost").del(key);
        return "Deleted";
    }
}

