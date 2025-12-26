package com.learning.Neetcode150.BinarySearch.Neetcode;

public class TimeMap {
   /* Map<String, List<Pair<Integer, String>>> keyStore;

    public TimeMap() {
        keyStore = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        if(keyStore.containsKey(key)){
            List<Pair<Integer, String>> list = keyStore.get(key);
            list.add(new Pair<Integer, String>(timestamp, value));
            keyStore.put(key, list);
        }else{
            keyStore.put(key, Arrays.asList(new Pair<Integer, String>(timestamp, value)));
        }
    }

    public String get(String key, int timestamp) {
        List<Pair<Integer, String>> pairList = keyStore.get(key);
        if(pairList == null && pairList.isEmpty()) {
            return  null;
        }else{
            int left = 0;
            int right = pairList.size() - 1;
            String result = "";

            while (left < right){
                int mid = left + (right - left)/2;
                if(pairList.get(mid).getKey() <= timestamp){
                    result = pairList.get(mid).getValue();
                    left = mid + 1;
                }else{
                    right = mid - 1;
                }
            }
            return result;
        }

    }*/
}
