package com.krishu.proxycache.Service;

import com.krishu.proxycache.Model.Cache;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class CacheService {
    private Map<String, Cache> caches= new ConcurrentHashMap<>();
    private long hits;
    private long miss;

    public Cache get(String key){
        Cache c=caches.get(key);
        if(c!=null){
            hits++;
        }else{
            miss++;
        }
        return c;
    }

    public void put(String key,Cache c){
        caches.put(key,c);
    }

    public void clear(){
        caches.clear();
    }

    public long getHits() {
        return hits;
    }

    public void setHits(long hits) {
        this.hits = hits;
    }

    public long getMiss() {
        return miss;
    }

    public void setMiss(long miss) {
        this.miss = miss;
    }
}
