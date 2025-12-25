package org.example.array_hashing_test;

import org.example.array_hashing.SquareOfASortedArray;
import org.junit.Assert;
import org.junit.Test;

public class SquareOfASortedArrayTest {
    SquareOfASortedArray squareOfASortedArray = new SquareOfASortedArray();

    @Test
    public void shouldHandleMixedNumbers() {
        int[] nums = {-4, -1, 0, 3, 10};
        Assert.assertArrayEquals(new int[]{0, 1, 9, 16, 100}, squareOfASortedArray.squareOfAsortedArray(nums));
    }

    @Test
    public void shouldHandleMixedNumbers2() {
        int[] nums = {-7, -3, 2, 3, 11};
        Assert.assertArrayEquals(new int[]{4, 9, 9, 49, 121}, squareOfASortedArray.squareOfAsortedArray(nums));
    }

    @Test
    public void shouldHandleAllNegativeNumbers() {
        int[] nums = {-5, -3, -2, -1};
        Assert.assertArrayEquals(new int[]{1, 4, 9, 25}, squareOfASortedArray.squareOfAsortedArray(nums));
    }

    @Test
    public void shouldHandleAllPositiveNumbers() {
        int[] nums = {1, 2, 3, 4};
        Assert.assertArrayEquals(new int[]{1, 4, 9, 16}, squareOfASortedArray.squareOfAsortedArray(nums));
    }

    @Test
    public void shouldHandleSingleElement() {
        int[] nums = {-9};
        Assert.assertArrayEquals(new int[]{81}, squareOfASortedArray.squareOfAsortedArray(nums));
    }

    @Test
    public void shouldHandleEmptyArray() {
        int[] nums = {};
        Assert.assertArrayEquals(new int[]{}, squareOfASortedArray.squareOfAsortedArray(nums));
    }

    @Test
    public void shouldHandleZeros() {
        int[] nums = {0, 0, 0};
        Assert.assertArrayEquals(new int[]{0, 0, 0}, squareOfASortedArray.squareOfAsortedArray(nums));
    }
}
