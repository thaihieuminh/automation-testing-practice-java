package org.example;

import org.junit.Assert;
import org.junit.Test;

public class Task1Test {
    @Test
    public void tc1() {
        Assert.assertTrue(Task1.isVowel("a"));
    }
    @Test
    public void tc2() {
        Assert.assertTrue(Task1.isVowel("e"));
    }
    @Test
    public void tc3() {
        Assert.assertTrue(Task1.isVowel("i"));
    }
    @Test
    public void tc4() {
        Assert.assertTrue(Task1.isVowel("o"));
    }
    @Test
    public void tc5() {
        Assert.assertTrue(Task1.isVowel("u"));
    }
    @Test
    public void tc6() {
        Assert.assertFalse(Task1.isVowel(" "));
    }
    @Test
    public void tc7() {
        Assert.assertFalse(Task1.isVowel("as"));
    }
    @Test
    public void tc8() {
        Assert.assertFalse(Task1.isVowel("null"));
    }
    @Test
    public void tc9() {
        Assert.assertFalse(Task1.isVowel("t"));
    }
    @Test
    public void tc10() {
        Assert.assertTrue(Task1.isVowel("A"));
    }
}
