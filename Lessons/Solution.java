package Lessons;

import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String inputStr = sc.nextLine();
        boolean palindrome = true;
        int left = 0;
        int right = inputStr.length() - 1;

        while (left < right) {
            if (inputStr.charAt(left) != inputStr.charAt(right)) {
                palindrome = false;
                break;
            }
            left++;
            right--;
        }

        System.out.println(palindrome ? "Palindrome" : "Not Palindrome");
        sc.close();
    }
}
