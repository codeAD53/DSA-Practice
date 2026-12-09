import java.util.Scanner;

public class Solution_2P{
    public double findMedianSortedArrays(int[] nums1, int[] nums2){
        int m = nums1.length;
        int n = nums2.length;

        int left = 0, right = 0, m1 = 0, m2 = 0;

        for(int i = 0; i<=(m+n)/2; i++){
            m2 = m1;
            if(left != m && right != n){
                if(nums1[left] <= nums2[right]){
                    m1 = nums1[left++];
                }else{
                    m1 = nums2[right++];
                }
            }else if(left < m){
                m1 = nums1[left++];
            }else{
                m1 = nums2[right++];
            }
        }
        if((m+n) % 2 == 1){
            return (double)m1;
        }else{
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

        Solution_2P solution = new Solution_2P();
        double result = solution.findMedianSortedArrays(nums1, nums2);
        System.out.printf("%.5f",result);
        System.out.println();
    }
    sc.close();
    }
}