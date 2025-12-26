package org.example.twoPointer_string_test;

import org.example.twoPointer_string.RomanToInteger;
import org.junit.Assert;
import org.junit.Test;

public class RomanToIntegerTest {
    RomanToInteger romanToInteger = new RomanToInteger();

    @Test
    public void testExample1() {
        Assert.assertEquals(3, romanToInteger.romanToInt("III"));
    }

    @Test
    public void testExample2() {
        Assert.assertEquals(58, romanToInteger.romanToInt("LVIII"));
    }

    @Test
    public void testExample3() {
        Assert.assertEquals(1994, romanToInteger.romanToInt("MCMXCIV"));
    }

    @Test
    public void testSingleCharacter() {
        Assert.assertEquals(5, romanToInteger.romanToInt("V"));
        Assert.assertEquals(5, romanToInteger.romanToInt("V"));
        Assert.assertEquals(10, romanToInteger.romanToInt("X"));
    }

    @Test
    public void testSubtractiveNotation() {
        Assert.assertEquals(4, romanToInteger.romanToInt("IV"));
        Assert.assertEquals(9, romanToInteger.romanToInt("IX"));
        Assert.assertEquals(40, romanToInteger.romanToInt("XL"));
        Assert.assertEquals(90, romanToInteger.romanToInt("XC"));
        Assert.assertEquals(400, romanToInteger.romanToInt("CD"));
        Assert.assertEquals(900, romanToInteger.romanToInt("CM"));
    }
}
