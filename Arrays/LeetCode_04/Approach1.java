package Arrays.LeetCode_04;

import java.util.Arrays;
import java.util.Scanner;

// Brute Force Approach: O(m + n)log( m + n)
public class Approach1 {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;
        int[] mergedArr = new int[m+n];
        int k = 0;
        for(int i = 0;i<m;i++){
            mergedArr[k++] = nums1[i];
        }
        for(int i  = 0;i<n;i++){
            mergedArr[k++] = nums2[i];
        }
        Arrays.sort(mergedArr);
        int total = mergedArr.length;
        if(total % 2 == 1){
            return (double)mergedArr[total/2];
        } else {
            int a = mergedArr[total / 2 - 1];
            int b = mergedArr[total / 2];
            return ((double) a + (double) b) / 2.0;
        }

    }
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        int m = sc.nextInt();
        int[] nums1 = new int[m];
        for(int i = 0;i<m;i++){
            nums1[i] = sc.nextInt();
        }

        int n = sc.nextInt();
        int[] nums2 = new int[n];
        for(int j = 0; j<n;j++){
            nums2[j] = sc.nextInt();
        }

        Approach1 solution = new Approach1();
        double result = solution.findMedianSortedArrays(nums1, nums2);
        System.out.printf("%.5f",result);
        sc.close();
    }
}
