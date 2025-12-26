package com.learning.Neetcode150.StackNdQueue;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class LRUCache {
    int capacity;
    Map<Integer, Integer> map ;

    public LRUCache(int capacity) {

        this.capacity = capacity;
        this.map = new LinkedHashMap<Integer, Integer>(capacity,0.75f,true){
          protected boolean removeEldestEntry(Map.Entry<Integer, Integer> entry){
              return size() > LRUCache.this.capacity;
          }
        };
    }

    public int get(int key) {
        if(map.containsKey(key)){
            return map.get(key);
        }
        return -1;
    }

    public void put(int key, int value) {
        if (map.keySet().size() == capacity){
            map.remove(map.keySet().stream().findFirst().get());
        }
        map.put(key,value);
    }

    public static void main(String[] args) {
        LRUCache lRUCache = new LRUCache(2);
        lRUCache.put(1, 1);  // cache: {1=1}
        lRUCache.put(2, 2);  // cache: {1=10, 2=2}
        lRUCache.get(1);  // 1
        lRUCache.put(3, 3);  // cache: {2=2, 3=3}, key=1 was evicted
        lRUCache.get(2);      // returns 2
        lRUCache.put(4, 4); // 3=3 4=4
        lRUCache.get(1);      // return -1 (not found)
        lRUCache.get(3);   //3
        lRUCache.get(4);  //4
    }
}
