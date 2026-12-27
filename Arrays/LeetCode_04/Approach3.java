package Arrays.LeetCode_04;

import java.util.Scanner;

// Brute Force Approach Without Array library
public class Approach3 {
    public static double findMedianSortedArrays(int[] nums1, int[] nums2){
        int m = nums1.length;
        int n = nums2.length;

        int total = m+n;
        int idx1 =  (total/2)-1; //1
        int idx2 = total/2;//2
        int i = 0; // 1
        int j = 0; // 1
        int k = 0; // 2
        int element1 = -1;
        int element2 = -1;
        while(i<m && j <n){
            if(nums1[i] < nums2[j]){
                if(k == idx1){
                    element1 = nums1[i]; 
                }
                if(k == idx2){
                    element2 = nums1[i];
                }
                i++;
                
            }else{
                if(k == idx1){
                    element1 = nums2[j];
                }
                if(k == idx2){
                    element2 = nums2[j];
                }
                j++;
                
            }
            k++;
        }
        while(i<m){
            if(k == idx1){
                    element1 = nums1[i];
                }
                if(k == idx2){
                    element2 = nums1[i];
                }
                i++;
                k++;
                
        }
        while(j<n){
            if(k == idx1){
                    element1 = nums2[j];
                }
                if(k == idx2){
                    element2 = nums2[j];
                }
                j++;
                k++;
                
        }


        return total % 2 != 0 ? (double)element2 : ((double)element1 + (double)element2) / 2.0;
        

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
