package Arrays.LeetCode_04;

import java.util.Scanner;

// Brute Force Approach Without Array library
public class Approach2 {
    public static double findMedianSortedArrays(int[] nums1, int[] nums2){
        int m = nums1.length;
        int n = nums2.length;

        int[] mergeArr = new int[m+n];
        int i = 0;
        int j = 0;
        int k = 0;
        while(i<m && j <n){
            if(nums1[i] < nums2[j]){
                mergeArr[k++] = nums1[i++];
            }else{
                mergeArr[k++] = nums2[j++];
            }
        }

        while(i<n){
            mergeArr[k++] = nums1[i++];
        }
        while(j<n){
            mergeArr[k++] = nums2[j++];
        }

        int total = mergeArr.length;
        if(total%2 == 1){
            return (double)mergeArr[total/2];
        }
            return (mergeArr[total/2 - 1] + mergeArr[total/2]) / 2.0;
        

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int[] nums1 = new int[m];
        for(int i = 0; i<m; i++){
            nums1[i] = sc.nextInt();
        }

        int n = sc.nextInt();
        int[] nums2 = new int[n];
        for(int i = 0;i<n;i++){
            nums2[i] = sc.nextInt();
        }

        double result = findMedianSortedArrays(nums1, nums2);
        System.out.printf("%.5f",result);
        sc.close();
    }
}
