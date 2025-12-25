package org.example.array_hashing;

import java.util.HashMap;
import java.util.Map;

public class RansomNote {
//    public static boolean isRansom(String ransomNote, String magazine) {
//        if (s == null || t == null || s.length() > t.length()) {
//            return false;
//        }
//        // chon magazine lam bang goc de gen ransomNote
//        //magazine = abca, randomNote = abt
//        //key a = 2, b =1, c =1
//        // for a in magazine ==> Yes -> giam so luong a di 1 => magazine.map = bca
//        //     b in map => yes -> b giam -> b =0
//        //     -> return true
//        // t in map => no -> return false
//
//        Map<Character, Integer> map = new HashMap<>();
//        for( char ch : magazine.toCharArray()) {
//            map.put(ch, map.getOrDefault(ch, 0) + 1);
//        }
//
//        for (char ch : ransomNote.toCharArray()) {
//            if (!map.containsKey(ch) || map.get(ch) == 0) {
//                return false;
//            }
//            map.put(ch, map.get(ch) - 1);
//
//        }
//        return true;

    public boolean isRansom(String ransomNote, String magazine) {
        Map<Character, Integer> magazineMap = new java.util.HashMap<>();
        for (char ch : magazine.toCharArray()) {
            magazineMap.put(ch, magazineMap.getOrDefault(ch, 0) + 1);
        }
        for (char ch : ransomNote.toCharArray()) {
            if (!magazineMap.containsKey(ch) || magazineMap.get(ch) == 0) {
                return false;
            }
            magazineMap.put(ch, magazineMap.get(ch) - 1);
        }
        return true;

    }
}
