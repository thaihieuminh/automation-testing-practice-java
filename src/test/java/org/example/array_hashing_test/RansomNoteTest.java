package org.example.array_hashing;

import org.example.Task1;
import org.junit.Assert;
import org.junit.Test;

public class RansomNoteTest {
    RansomNote ransomNote = new RansomNote();

    @Test
    public void shouldReturnTrueWhenRansomCanBeConstructed() {
        String ransom = "aa";
        String magazine = "aab";
        boolean result = ransomNote.isRansom(ransom, magazine);
        Assert.assertTrue(result);
    }

    @Test
    public void shouldReturnFalseWhenRansomCannotBeConstructed() {
        String ransom = "aa";
        String magazine = "ab";
        boolean result = ransomNote.isRansom(ransom, magazine);
        Assert.assertFalse(result);
    }

    @Test
    public void shouldReturnTrueWhenBothEmpty() {
        String ransom = "";
        String magazine = "";
        boolean result = ransomNote.isRansom(ransom, magazine);
        Assert.assertTrue(result);
    }

    @Test
    public void shouldReturnFalseWhenRansomNotEmptyAndMagazineEmpty() {
        String ransom = "a";
        String magazine = "";
        boolean result = ransomNote.isRansom(ransom, magazine);
        Assert.assertFalse(result);
    }

    @Test
    public void shouldReturnTrueWhenRansomAndMagazineAreIdentical() {
        String ransom = "abc";
        String magazine = "abc";
        boolean result = ransomNote.isRansom(ransom, magazine);
        Assert.assertTrue(result);
    }

    @Test
    public void shouldReturnFalseWhenMagazineLacksCharacters() {
        String ransom = "abcd";
        String magazine = "abc";
        boolean result = ransomNote.isRansom(ransom, magazine);
        Assert.assertFalse(result);
    }

    @Test
    public void shouldReturnTrueWhenSpecialCharactersIncluded() {
        String ransom = "a!b@c#";
        String magazine = "c#b@a!";
        boolean result = ransomNote.isRansom(ransom, magazine);
        Assert.assertTrue(result);
    }

    @Test
    public void shouldReturnFalseWhenMagazineHasInsufficientCharacterCount() {
        String ransom = "aaab";
        String magazine = "aab";
        boolean result = ransomNote.isRansom(ransom, magazine);
        Assert.assertFalse(result);
    }

    //test boundary
    @Test
    public void shouldReturnTrueWhenRansomAndMagazineAreLargeButValid() {
        String ransom = "a".repeat(10^5) + "b".repeat(10^5);
        String magazine = "b".repeat(10^5) + "a".repeat(10^5);
        boolean result = ransomNote.isRansom(ransom, magazine);
        Assert.assertTrue(result);
    }

    @Test
    public void shouldReturnFalseWhenRansomIsLargerThanMagazine() {
        String ransom = "a".repeat(10000);
        String magazine = "a".repeat(1000);
        boolean result = ransomNote.isRansom(ransom, magazine);
        Assert.assertFalse(result);
    }


}
