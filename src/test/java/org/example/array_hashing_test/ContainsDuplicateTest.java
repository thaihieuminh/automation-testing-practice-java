package org.example.array_hashing_test;

import org.example.array_hashing.ContainsDuplicate;
import org.junit.Assert;
import org.junit.Test;

import static org.junit.Assert.assertTrue;

public class ContainsDuplicateTest {
    ContainsDuplicate containsDuplicate = new ContainsDuplicate();

    @Test
    public void shouldReturnTrueWhenDuplicatesExist() {
        int[] nums = {1, 2, 3, 1};
        Assert.assertTrue(containsDuplicate.containsDuplicate(nums));
    }

    @Test
    public void shouldReturnFalseWhenNoDuplicates() {
        int[] nums = {1, 2, 3, 4};
        Assert.assertFalse(containsDuplicate.containsDuplicate(nums));
    }

    @Test
    public void shouldReturnFalseForEmptyArray() {
        int[] nums = {};
        assert !containsDuplicate.containsDuplicate(nums);
    }

    @Test
    public void shouldReturnTrueForAllDuplicates() {
        int[] nums = {5, 5, 5, 5};
        assertTrue(containsDuplicate.containsDuplicate(nums));
    }

    @Test
    public void shouldReturnTrueForNegativeAndPositiveDuplicates() {
        int[] nums = {-1, -2, -3, -1};
        assertTrue(containsDuplicate.containsDuplicate(nums));
    }

    @Test
    public void shouldReturnTrueWhenMultipleDuplicatesExist() {
        int[] nums = {1,1,1,3,3,4,3,2,4,2};
        Assert.assertTrue(containsDuplicate.containsDuplicate(nums));
    }

    @Test
    public void shouldReturnFalseForSingleElement() {
        int[] nums = {10};
        Assert.assertFalse(containsDuplicate.containsDuplicate(nums));
    }

    @Test
    public void shouldWorkWithLargeNumbers() {
        int[] nums = {Integer.MAX_VALUE, 1, 2, Integer.MAX_VALUE};
        Assert.assertTrue(containsDuplicate.containsDuplicate(nums));
    }

}
