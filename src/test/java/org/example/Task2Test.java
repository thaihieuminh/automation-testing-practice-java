package org.example;

import org.junit.Assert;
import org.junit.Test;

public class Task2Test {
    @Test
    public void tc1() {
        var rs = Task2.countVowels("hello");
        Assert.assertEquals(2, rs);
    }

    @Test
    public void tc2() {
        var rs = Task2.countVowels("Education");
        Assert.assertEquals(5, rs);
    }

    @Test
    public void tc3() {
        var rs = Task2.countVowels(null);
        Assert.assertEquals(0, rs);
    }

    @Test
    public void tc4() {
        var rs = Task2.countVowels("");
        Assert.assertEquals(0, rs);
    }

    @Test
    public void tc5() {
        var rs = Task2.countVowels("rhythm");
        Assert.assertEquals(0, rs);
    }
}
