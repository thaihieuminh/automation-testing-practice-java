package org.example;

public class Task1 {
    public static boolean isVowel2(String charInput) {
        if (charInput == null || charInput.length() != 1) {
            return false;
        }
        char c = Character.toLowerCase(charInput.charAt(0));
        return "aeiou".indexOf(c) >= 0;
    }

    public static boolean isVowel(String charInput) {
        if (charInput == null || charInput.length() != 1) {
            return false;
        }
        if ("a".equals(charInput)) return true;
        if ("e".equals(charInput)) return true;
        if ("i".equals(charInput)) return true;
        if ("o".equals(charInput)) return true;
        if ("u".equals(charInput)) return true;
        if ("A".equals(charInput)) return true;
        if ("E".equals(charInput)) return true;
        if ("I".equals(charInput)) return true;
        if ("O".equals(charInput)) return true;
        if ("U".equals(charInput)) return true;
        return false;
    }

    public static void  main(String[] args) {
        var result1 = isVowel("a");
        System.out.println(result1);
        var result2 = isVowel("null");
        System.out.println(result2);
    }
}
