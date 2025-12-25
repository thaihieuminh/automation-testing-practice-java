package org.example.array_hashing_test;

import org.example.array_hashing.TwoSum;
import org.junit.Assert;
import org.junit.Test;

public class TwoSumTest {
    TwoSum twoSum = new TwoSum();

    //Happy case
    //TC1
    @Test
    public void shouldReturnCorrectIndicesV1() {
        int [] nums = {2, 7, 11,15};
        int target = 9;
        var rs = twoSum.twoSum(nums, target);
        Assert.assertArrayEquals(new int[] {0, 1}, rs);
    }

    //TC2
    @Test
    public void shouldReturnCorrectIndicesV2() {
        int [] nums = {3,2,4};
        int target = 6;
        var rs = twoSum.twoSum(nums, target);
        Assert.assertArrayEquals(new int[] {1,2}, rs);
    }

    //TC3
    @Test
    public void shouldReturnCorrectIndicesV3() {
        int [] nums = {3,3};
        int target = 6;
        var rs = twoSum.twoSum(nums, target);
        Assert.assertArrayEquals(new int[] {0,1}, rs);
    }

    // vị trí ko liền kề
    @Test
    public void shouldReturnCorrectIndicesV4() {
        int [] nums = {1,3,5,8};
        int target = 9;
        var rs = twoSum.twoSum(nums, target);
        Assert.assertArrayEquals(new int[] {0, 3}, rs);
    }

    // số âm
    @Test
    public void shouldReturnCorrectIndicesV5() {
        int [] nums = {-9, -8, -5, -3};
        int target = -12;
        var rs = twoSum.twoSum(nums, target);
        Assert.assertArrayEquals(new int[] {0,3}, rs);
    }

    // vừa số âm vừa số dương
    @Test
    public void shouldReturnCorrectIndicesV6() {
        int [] nums = {1,3,-5,8};
        int target = -4;
        var rs = twoSum.twoSum(nums, target);
        Assert.assertArrayEquals(new int[] {0,2}, rs);
    }

    // target ko có trong mảng
    @Test
    public void shouldReturnCorrectIndicesV7() {
        int [] nums = {1,3,5,8};
        int target = 12;
        var rs = twoSum.twoSum(nums, target);
        Assert.assertArrayEquals(new int[] {-1, -1}, rs);
    }


}
