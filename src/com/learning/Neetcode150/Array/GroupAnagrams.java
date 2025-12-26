package com.learning.Neetcode150.Array;

import java.util.*;

public class GroupAnagrams {

    public static void main(String[] args) {
        String[] strs={"act","pots","tops","cat","stop","hat"};
        groupAnagrams(strs);
    }

    public static List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> groupAnagramList = new ArrayList<>();
        Map<String, Boolean> map = new HashMap<>();
        for(int i = 0;i< strs.length;i++){
            List<String> list = new ArrayList<>();
            String str1 = strs[i];
            if(!map.containsKey(str1)){
                list.add(str1);
                for(int j=i+1; j< strs.length; j++){
                    String str2 = strs[j];
                    boolean isAnagram = isAnagram(str1,str2);
                    if(isAnagram){
                        list.add(str2);
                        map.put(str2,true);
                    }
                }
                groupAnagramList.add(list);
            }

        }

        return groupAnagramList;
    }

    public static boolean isAnagram(String s, String t) {

        char[] sCHar = s.toCharArray();
        char[] tChar = t.toCharArray();
        if(sCHar.length != tChar.length){
            return false;
        }
        Arrays.sort(sCHar);
        Arrays.sort(tChar);
        boolean isAnagram = true;
        for(int i =0;i<sCHar.length;i++){
            if(sCHar[i] != tChar[i]){
                isAnagram = false;
                break;
            }
        }
        return isAnagram;
    }


}
