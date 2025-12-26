package org.example.twoPointer_string_test;

import org.example.twoPointer_string.BackspaceStringCompare;
import org.junit.Assert;
import org.junit.Test;

public class BackspaceStringCompareTest {
    BackspaceStringCompare backspaceStringCompare = new BackspaceStringCompare();

    @Test
    public void testExample1() {
        Assert.assertTrue(backspaceStringCompare.backspaceCompare("ab#c", "ad#c"));
    }

    @Test
    public void testExample2() {
        Assert.assertTrue(backspaceStringCompare.backspaceCompare("ab##", "c#d#"));
    }

    @Test
    public void testDifferentStrings() {
        Assert.assertFalse(backspaceStringCompare.backspaceCompare("a#c", "b"));
    }

    @Test
    public void testBothEmptyStrings() {
        Assert.assertTrue(backspaceStringCompare.backspaceCompare("", ""));
    }

    @Test
    public void testOneEmptyString() {
        Assert.assertTrue(backspaceStringCompare.backspaceCompare("a##", ""));
    }

    @Test
    public void testNoBackspaces() {
        Assert.assertFalse(backspaceStringCompare.backspaceCompare("abc", "abd"));
    }

    @Test
    public void testAllBackspaces() {
        Assert.assertTrue(backspaceStringCompare.backspaceCompare("###", "##"));
    }



}
