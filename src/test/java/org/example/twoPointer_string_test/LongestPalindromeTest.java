package org.example.twoPointer_string_test;

import org.example.twoPointer_string.LongestPalindrome;
import org.junit.Assert;
import org.junit.Test;

public class LongestPalindromeTest {
    LongestPalindrome longestPalindrome = new LongestPalindrome();

    @Test
    public void testExample1() {
        String result = longestPalindrome.longestPalindrome("babad");
        Assert.assertTrue(result.equals("bab") || result.equals("aba"));
    }

    @Test
    public void testExample2() {
        String result = longestPalindrome.longestPalindrome("cbbd");
        Assert.assertEquals("bb", result);
    }

    @Test
    public void testSingleCharacter() {
        String result = longestPalindrome.longestPalindrome("a");
        Assert.assertEquals("a", result);
    }

    @Test
    public void testAllSameCharacters() {
        String result = longestPalindrome.longestPalindrome("aaaa");
        Assert.assertEquals("aaaa", result);
    }


    @Test
    public void testFullPalindrome() {
        String result = longestPalindrome.longestPalindrome("racecar");
        Assert.assertEquals("racecar", result);
    }

    @Test
    public void testEmptyString() {
        String result = longestPalindrome.longestPalindrome("");
        Assert.assertEquals("", result);
    }
}
