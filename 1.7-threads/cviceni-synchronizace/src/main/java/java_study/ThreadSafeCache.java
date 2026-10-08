package java_study;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ThreadSafeCache {



    // TODO: vhodná datová struktura
    Map<Integer, Integer> cache = new ConcurrentHashMap<>();

    public ThreadSafeCache(Map<Integer, Integer> cache) {
        this.cache = cache;
    }

    public int getOrCompute(int input) {
        // pokud už máme výsledek pro `input` spočítaný, vrať ho z cache
        // pokud ne, spočítej pomocí expensiveComputation(input), ulož do cache a vrať
        return cache.computeIfAbsent(input, k -> expensiveComputation(k));
    }

    private int expensiveComputation(int input) {
        try { Thread.sleep(50); } catch (InterruptedException e) {}
        return input * input;
    }

    public Map<Integer, Integer> getCache() {
        return cache;
    }

}

