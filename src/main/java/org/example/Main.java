package org.example;

import java.io.IOException;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) throws IOException {
//        W2Test w2Test = new W2Test();
//        String[] s = w2Test.fizzBuzz(13, 19);
//        Arrays.asList(s).forEach(System.out::println);
//        System.out.println("isPalindrome:" + w2Test.isPalindrome("aCa"));                      // true
//        System.out.println("isPalindrome:" + w2Test.isPalindrome("acc"));                      // false
//        System.out.println("isPalindrome:" + w2Test.isPalindrome("01234567899876543210"));      // true
//        System.out.println("isPalindrome:" + w2Test.isPalindrome("stressedesserts"));           // true
//        System.out.println("isPalindrome:" + w2Test.isPalindrome("strEssedesserts"));
//
//        System.out.println("isAnagram:" + w2Test.isAnagram("abc", "bca"));
//        System.out.println("isAnagram:" + w2Test.isAnagram("abc", "aac"));
//        System.out.println("isAnagram:" + w2Test.isAnagram("123456", "1543a"));
//        System.out.println("isAnagram:" + w2Test.isAnagram("statueofliberty", "builttostayfree"));
//
//        System.out.println("countCharacters:" + w2Test.countCharacters("hello"));
//
//        int count = 0;
//
//        for (int i = 1; i <= 100; i++) {
//            String number = Integer.toString(i);
//            for (int j = 0; j < number.length(); j++) {
//                if (number.charAt(j) == '8') {
//                    count++;
//                }
//            }
//        }

        String s="abbaca";
        StringBuilder builder = new StringBuilder();
        boolean bool = false;
        do
        {
            for(int i = 0; i< s.length() - 1;i++){
            if(s.charAt(i) == s.charAt(i+1)){
                s.replaceAll(String.valueOf(s.charAt(i)), "");
                bool = true;

            }else{
                bool = false;
            }

        }
        } while (bool);

        System.out.println(s);



    }
}