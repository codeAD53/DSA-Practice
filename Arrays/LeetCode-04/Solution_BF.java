import java.util.Arrays;
import java.util.Scanner;

public class Solution_BF {
    
    // Brute Force Method
    public double findMedianSortedArrays(int[] nums1, int[] nums2){
        int m = nums1.length;
        int n = nums2.length;

        int k = 0;
        int[] merged = new int[m+n];
        for(int i = 0; i<m; i++){
            merged[k++] = nums1[i];
        }

        for(int i = 0; i<n; i++){
            merged[k++] = nums2[i];
        }

        Arrays.sort(merged);

        int total = merged.length;
        if(total % 2 == 1){
            return merged[total/2];
        }else{
            int m1 = merged[total/2];
            int m2 = merged[total/2 - 1];
            return ((double)m1 + (double)m2) / 2.0;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();
        while(T-- > 0){
        int m = sc.nextInt();
        int[] nums1 = new int[m];

        for(int i = 0; i<m; i++){
            nums1[i] = sc.nextInt();
        }
        int n = sc.nextInt();
        int[] nums2 = new int[n];

        for(int i = 0; i<n; i++){
            nums2[i] = sc.nextInt();
        }

        Solution_BF solution = new Solution_BF();
        double result = solution.findMedianSortedArrays(nums1, nums2);
        System.out.printf("%.5f",result);
        System.out.println();
    }
    sc.close();
    }
}



