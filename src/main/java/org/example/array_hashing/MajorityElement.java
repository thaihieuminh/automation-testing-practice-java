package org.example.array_hashing;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class MajorityElement {

    //[3,2,3] ==> 3 ==> 2, 2==>1
    // time complexity: O(n)
    public Integer majorityElement(int[] nums) {
        Map<Integer, Integer> countMap = new HashMap<>();
        for (int num : nums) {
            countMap.put(num,countMap.getOrDefault(num, 0) + 1);
            if (countMap.get(num) > nums.length / 2) {
                return num;
            }
        }
        return null; // ko thoa dk
    }

    // time complexity: O(n log n)
    // 2,2,1,1,1,3,3 ==> 1,1,1,2,2,3,3 ==> 7/2 = 3 ==> nums[3] = 2
    // [-1,-1,-1,2,2,3,3] ==> 7/2 = 3 ==> nums[3] = 2
    public Integer majorityElementV2(int [] nums) {
        Arrays.sort(nums);
        return nums[nums.length / 2];
    }
}
