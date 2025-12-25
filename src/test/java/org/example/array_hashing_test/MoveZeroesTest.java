package org.example.array_hashing_test;

import org.example.array_hashing.MoveZeroes;
import org.junit.Assert;
import org.junit.Test;

public class MoveZeroesTest {
    MoveZeroes moveZeroes = new MoveZeroes();

    @Test
    public void shouldMoveZeroesToEnd() {
        int[] nums = {0, 1, 0, 3, 12};
        moveZeroes.moveZeroes(nums);
        Assert.assertArrayEquals(new int[]{1, 3, 12, 0, 0}, nums);
    }

    @Test
    public void shouldHandleNoZeroes() {
        int[] nums = {1, 2, 3, 4};
        moveZeroes.moveZeroes(nums);
        Assert.assertArrayEquals(new int[]{1, 2, 3, 4}, nums);
    }

    @Test
    public void shouldHandleAllZeroes() {
        int[] nums = {0, 0, 0, 0};
        moveZeroes.moveZeroes(nums);
        Assert.assertArrayEquals(new int[]{0, 0, 0, 0}, nums);
    }

    @Test
    public void shouldHandleEmptyArray() {
        int[] nums = {};
        moveZeroes.moveZeroes(nums);
        Assert.assertArrayEquals(new int[]{}, nums);
    }

    @Test
    public void shouldHandleSingleElementZero() {
        int[] nums = {0};
        moveZeroes.moveZeroes(nums);
        Assert.assertArrayEquals(new int[]{0}, nums);
    }

    @Test
    public void shouldHandleZeroAtEnd() {
        int[] nums = {1, 2, 3, 0};
        moveZeroes.moveZeroes(nums);
        Assert.assertArrayEquals(new int[]{1, 2, 3, 0}, nums);
    }
}
