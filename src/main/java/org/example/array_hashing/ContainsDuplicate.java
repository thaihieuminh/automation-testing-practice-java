package org.example.array_hashing;
import java.util.*;


public class ContainsDuplicate {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> set = new HashSet<>();

        for (int num : nums) {
            if (!set.add(num)) {
                return true; // đã tồn tại
            }
        }
        return false;
    }
}
