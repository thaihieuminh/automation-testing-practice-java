package org.example.array_hashing_test;

import org.example.array_hashing.MissingNumber;
import org.junit.Assert;
import org.junit.Test;

public class MissingNumberTest {
    MissingNumber missingNumber = new MissingNumber();

    @Test
    public void shouldFindMissingNumberInMiddle() {
        int [] nums = {3,0,1};
        Assert.assertEquals(2, missingNumber.missingNumber(nums));
    }

    @Test
    public void shouldFindMissingNumberAtEnd() {
        int [] nums = {0,1};
        Assert.assertEquals(2, missingNumber.missingNumber(nums));
    }

    @Test
    public void shouldFindMissingNumberInLargerArray() {
        int [] nums = {9,6,4,2,3,5,7,0,1};
        Assert.assertEquals(8, missingNumber.missingNumber(nums));
    }

    @Test
    public void shouldFindMissingNumberAtStart() {
        int [] nums = {1,2};
        Assert.assertEquals(0, missingNumber.missingNumber(nums));
    }

    @Test
    public void shouldFindMissingNumberSingleElement() {
        int [] nums = {0};
        Assert.assertEquals(1, missingNumber.missingNumber(nums));
    }
}
