package com.practice.logical;

public class Palindrome {
    public static void main(String[] args) {
        String str = "racecar";
        boolean isPalindrome = Palindrome.isPalindrome(str);
        System.out.println("Is \"" + str + "\" a palindrome? " + isPalindrome);
        boolean isPalindrome2 = Palindrome.isPalindrome2(str);
        System.out.println("Is \"" + str + "\" a palindrome? " + isPalindrome2);
        String str2 = "A man, a plan, a canal: Panama";
        boolean isPalindrome3 = Palindrome.isPalindrome3(str2);
        System.out.println("Is \"" + str2 + "\" a palindrome? " + isPalindrome3);
    }

    public static Boolean isPalindrome1(String str) {
        if(str == null) {
            return false; // Return null for null input
        }

        for (int i = 0; i < str.length() / 2; i++) {
            if (str.charAt(i) != str.charAt(str.length() - 1 - i)) {
                return false;
            }
        }
        return true;
    }

    public static boolean isPalindrome(String input) {
        if ( input == null) {
            return false; // Return false for null input
        }
        if (input.equals("") || input.length() == 1) {
            return true; // Return true for empty string
        }
        int left = 0;
        int right = input.length() - 1;
        while(left <right) {
            if(input.charAt(left) != input.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static boolean isPalindrome2(String input) {
        StringBuilder reversed = new StringBuilder(input).reverse();
        if (input.equals(reversed.toString())) {
            return true;
        }
        return false;
    }

/**
 * Check if a given string is a palindrome, ignoring case and non-alphanumeric characters.
 * @param str
 * @return
 */
    public static boolean isPalindrome3(String str) {

        if (str == null) {
            return false;
        }

        int left = 0;
        int right = str.length() - 1;

        while (left < right) {

            if (!Character.isLetterOrDigit(str.charAt(left))) {
                left++;
                continue;
            }

            if (!Character.isLetterOrDigit(str.charAt(right))) {
                right--;
                continue;
            }

            char start = Character.toLowerCase(str.charAt(left));
            char end = Character.toLowerCase(str.charAt(right));

            if (start != end) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }
}
