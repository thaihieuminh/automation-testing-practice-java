package org.example.twoPointer_string;

import java.util.HashMap;
import java.util.Map;

public class RomanToInteger {

    public int romanToInt(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }
        Map<Character, Integer> romanMap = new HashMap<>();
        romanMap.put('I', 1);
        romanMap.put('V', 5);
        romanMap.put('X', 10);
        romanMap.put('L', 50);
        romanMap.put('C', 100);
        romanMap.put('D', 500);
        romanMap.put('M', 1000);

        int total = 0;
        int n = s.length();
        for (int i = 0; i < n; i++) {
            int currentValue = romanMap.get(s.charAt(i));
            int next = (i + 1 < n) ? romanMap.get(s.charAt(i + 1)) : 0;
            if (currentValue < next) {
                total -= currentValue;
            } else {
                total += currentValue;
            }
        }
        return total;
    }
}
