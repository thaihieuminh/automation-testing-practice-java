package org.example.array_hashing_test;

import org.example.array_hashing.MajorityElement;
import org.junit.Assert;
import org.junit.Test;

public class MajorityElementTest {

    MajorityElement majorityElement = new MajorityElement();

    @Test
    public void shouldReturnMajoritySimple() {
        int [] nums = {3,2,3};
        Assert.assertEquals(3, majorityElement.majorityElement(nums).intValue());
    }

    @Test
    public void shouldReturnMajorityV2() {
        int [] nums = {2,2,1,1,2,2};
        Assert.assertEquals(2, majorityElement.majorityElementV2(nums).intValue());
    }

    @Test
    public void shouldReturnNullWhenNoMajority() {
        int[] nums = {-1, -1, 2, 2, 3, 3};
        Assert.assertNull(majorityElement.majorityElement(nums));
    }


    @Test
    public void shouldReturnMajorityAllSameElements() {
        int [] nums = {5,5,5,5,5};
        Assert.assertEquals(5, majorityElement.majorityElement(nums).intValue());
    }

    @Test
    public void shouldReturnMajoritySingleElement() {
        int [] nums = {10};
        Assert.assertEquals(10, majorityElement.majorityElement(nums).intValue());
    }

    @Test
    public void shouldWorkWithLargeNumbers() {
        int[] nums = {Integer.MAX_VALUE, Integer.MAX_VALUE, 1};
        Assert.assertEquals(Integer.MAX_VALUE, majorityElement.majorityElement(nums).intValue());
    }


}
