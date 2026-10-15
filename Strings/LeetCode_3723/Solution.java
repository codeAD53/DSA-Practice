package Strings.LeetCode_3723;

import java.util.Scanner;

public class Solution {
    public static String maxSumOfSquares(int num, int sum){
        // Using Greedy Approach
        if(sum > 9 * num) return "";
        int nines = sum / 9;
        int remaining = sum % 9;
        StringBuilder result = new StringBuilder();
        for(int i = 0;i<nines;i++) result.append('9');
        if(remaining > 0) result.append((char)('0' + remaining));
        for(int i = nines + (remaining > 0 ? 1 : 0); i<num;i++) result.append('0');

        return result.toString();
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int sum = sc.nextInt();

        String result = maxSumOfSquares(num,sum);
        System.out.println(result);

        sc.close();
    }
}
