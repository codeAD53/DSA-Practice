import java.util.Scanner;

public class Solution_Bin {

    public double findMedianSortedArrays(int[] nums1, int[] nums2){
        int m = nums1.length;
        int n = nums2.length;

        if(m > n){
            return findMedianSortedArrays(nums2, nums1);
        }

        int left = 0, right = m;

        while (left <= right){ // Include the case where both pointers meet. including 0 and m. searching correct partition position
            int nums1Px = left + (right - left) / 2;
            int nums2Py = (m + n + 1) / 2 - nums1Px;

            // left halve
            int x1 = nums1Px == 0 ? Integer.MIN_VALUE : nums1[nums1Px - 1];
            int x2 = nums2Py == 0 ? Integer.MIN_VALUE : nums2[nums2Py - 1];

            // right half
            int x3 = nums1Px == m ? Integer.MAX_VALUE : nums1[nums1Px];
            int x4 = nums2Py == n ? Integer.MIN_VALUE : nums2[nums2Py];

            if(x1 <= x4 && x2 <= x3){
                if((m+n) % 2 == 1){
                    return Math.max(x1, x2);
                }else{
                    return (Math.max(x1,x2) + Math.min(x3,x4)) / 2.0;
                }
            }

            if(x1 > x4){
                right = nums1Px - 1;
            }else{
                left = nums1Px + 1;
            }
        }
        return 0;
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

        Solution_Bin solution = new Solution_Bin();
        double result = solution.findMedianSortedArrays(nums1, nums2);
        System.out.printf("%.5f",result);
        System.out.println();
    }
    sc.close();
    }
}
