package org.example.array_hashing;

import java.util.HashMap;
import java.util.Map;

public class ValidAnagram {
    public boolean isAnagram(String a, String b) {
        if (a == null || b == null ||
        a.length() != b.length()) {
            return false;
        }
        // y tung
        // map <key,value> // key: duy nhat
        // b = cad
        // for c in map ==> co ==> xoa c di,


        Map<Character, Integer> map = new HashMap<>();
        for (char ch : a.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        for (char ch : b.toCharArray()) {
            if (!map.containsKey(ch)) {
                return false;
            }
            map.put(ch, map.get(ch) - 1);
            if (map.get(ch) == 0) {
                map.remove(ch);
            }
        }
        return map.isEmpty();

    }
}
