package org.example;

public class Task2 {
    public static int countVowels(String inputString) {
        if(inputString == null || inputString.isEmpty()) {
            return 0;
        }
        int count = 0;
        for(int i = 0; i < inputString.length(); i++) {
            char ch = inputString.charAt(i);
            if (Task1.isVowel2(String.valueOf(ch))) {
                count++;
                // found
            }
        }


//        inputString.charAt(0);
        return count;
    }


}
