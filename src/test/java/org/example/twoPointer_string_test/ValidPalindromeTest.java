package org.example.twoPointer_string_test;

import org.example.twoPointer_string.ValidPalindrome;
import org.junit.Assert;
import org.junit.Test;

public class ValidPalindromeTest {
    ValidPalindrome validPalindrome = new ValidPalindrome();

    @Test
    public void testExample1() {
        Assert.assertTrue(validPalindrome.isPalindrome("A man, a plan, a canal: Panama"));
    }

    @Test
    public void testExample2() {
        Assert.assertFalse(validPalindrome.isPalindrome("race a car"));
    }

    @Test
    public void testExample3() {
        Assert.assertTrue(validPalindrome.isPalindrome(" "));
    }

    @Test
    public void testEmptyString() {
        Assert.assertTrue(validPalindrome.isPalindrome(""));
    }

    @Test
    public void testSingleCharacter() {
        Assert.assertTrue(validPalindrome.isPalindrome("a"));
    }

    @Test
    public void testSpecialCharacters() {
        Assert.assertTrue(validPalindrome.isPalindrome("!@#a#@!"));
    }

    @Test
    public void testMixedCase() {
        Assert.assertTrue(validPalindrome.isPalindrome("1a2b2a1"));
        Assert.assertFalse(validPalindrome.isPalindrome("1a2b3a1"));
    }

    @Test
    public void testNumericPalindrome() {
        Assert.assertTrue(validPalindrome.isPalindrome("12321"));
        Assert.assertFalse(validPalindrome.isPalindrome("12345"));
    }


}
