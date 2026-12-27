package Arrays.LeetCode_04;

import java.util.Scanner;

// Brute Force Approach Without Array library
public class Approach4 {
    public static double findMedianSortedArrays(int[] nums1, int[] nums2){
        if(nums1.length > nums2.length){
         return findMedianSortedArrays(nums1, nums2);
        }
        int m = nums1.length;
        int n = nums2.length;

        int left = 0;
        int right = m;

        while( left <= right){
            int Px = left + (right-left) / 2;
            int Py = (m+n+1)/ 2 - Px;

            // left half
            int x1 = Px == 0 ? Integer.MIN_VALUE : nums1[Px-1];
            int x2 = Py == 0 ? Integer.MIN_VALUE : nums2[Py-1];

            //Right half
            int x3 = (Px == m) ? Integer.MAX_VALUE:nums1[Px];
            int x4 = (Py == n) ? Integer.MAX_VALUE:nums2[Py];

            if(x1 <= x4 && x2 <= x3){ 
                if((m+n)%2 == 1){
                    return Math.max(x1, x2);
                }
                return Math.max(x1,x2) + Math.min(x3,x4) / 2.0;
            }
            if(x1 > x4){
                right = Px - 1;
            }else{
                left = Px + 1;
            }
        }
        return -1;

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
