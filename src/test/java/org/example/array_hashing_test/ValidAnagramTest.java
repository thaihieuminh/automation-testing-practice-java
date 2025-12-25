package org.example.array_hashing;

import org.example.Task1;
import org.junit.Assert;
import org.junit.Test;

public class ValidAnagramTest {
    ValidAnagram validAnagram = new ValidAnagram();

    // Test case 1: Anagram strings
    @Test
    public void shouldReturnTrueWhenAnagram() {
        String a = "anagram";
        String b = "nagaram";
        boolean result = validAnagram.isAnagram(a, b);
        Assert.assertTrue(result);
    }

    // Test case 2: Non-anagram strings
    @Test
    public void shouldReturnFalseWhenAnagram() {
        String a = "rat";
        String b = "cat";
        boolean result = validAnagram.isAnagram(a, b);
        Assert.assertFalse(result);
    }

    // Test case 3: Different lengths
    @Test
    public void shouldReturnFalseWhenDifferentLengths() {
        String a = "hello";
        String b = "helloo";
        boolean result = validAnagram.isAnagram(a, b);
        Assert.assertFalse(result);
    }

    // Test case 4: Empty strings
    @Test
    public void shouldReturnTrueWhenEmptyStrings() {
        String a = "";
        String b = "";
        boolean result = validAnagram.isAnagram(a, b);
        Assert.assertTrue(result);
    }

    // Test case 5: Null strings
    @Test
    public void shouldReturnFalseWhenNullStrings() {
        String a = null;
        String b = "test";
        boolean result = validAnagram.isAnagram(a, b);
        Assert.assertFalse(result);
    }

    // Test case 6: Case sensitivity
    @Test
    public void shouldReturnFalseWhenCaseSensitive() {
        String a = "Listen";
        String b = "Silent";
        boolean result = validAnagram.isAnagram(a, b);
        Assert.assertFalse(result);
    }

    // Test case 7: Special characters
    @Test
    public void shouldReturnTrueWhenSpecialCharacters() {
        String a = "a!b@c#";
        String b = "c#b@a!";
        boolean result = validAnagram.isAnagram(a, b);
        Assert.assertTrue(result);
    }

    // Test case 8: Unicode characters
    @Test
    public void shouldReturnTrueWhenUnicodeCharacters() {
        String a = "你好";
        String b = "好你";
        boolean result = validAnagram.isAnagram(a, b);
        Assert.assertTrue(result);
    }

    // Test case 9: Long strings
    @Test
    public void shouldReturnTrueWhenLongStrings() {
        String a = "a".repeat(1000) + "b".repeat(1000);
        String b = "b".repeat(1000) + "a".repeat(1000);
        boolean result = validAnagram.isAnagram(a, b);
        Assert.assertTrue(result);
    }

    // Test case 10: Single character strings
    @Test
    public void shouldReturnTrueWhenSingleCharacterStrings() {
        String a = "x";
        String b = "x";
        boolean result = validAnagram.isAnagram(a, b);
        Assert.assertTrue(result);
    }

    // Test case 11: Single character different strings
    @Test
    public void shouldReturnFalseWhenSingleCharacterDifferentStrings() {
        String a = "x";
        String b = "y";
        boolean result = validAnagram.isAnagram(a, b);
        Assert.assertFalse(result);
    }

    // Test case 12: Repeated characters
    @Test
    public void shouldReturnTrueWhenRepeatedCharacters() {
        String a = "aaabbb";
        String b = "aaabbb";
        boolean result = validAnagram.isAnagram(a, b);
        Assert.assertTrue(result);
    }




}
