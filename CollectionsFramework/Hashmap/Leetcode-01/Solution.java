import java.util.HashMap;
import java.util.Scanner;


public class Solution {

    public int[] twoSum(int[] nums, int target){
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i<nums.length; i++){
            int complement = target - nums[i];
            if(!map.containsKey(complement)){
                map.put(nums[i], i);
            }else{
                return new int[]{map.get(complement), i};
            }
        }
        return null;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-- > 0){
            int m = sc.nextInt();
            int[] nums = new int[m];
            for(int i = 0;i<m;i++){
                nums[i] = sc.nextInt();
            }
            int target = sc.nextInt();
            Solution sol = new Solution();
            int[] result = sol.twoSum(nums, target);
            System.out.println("Result Indicies "+"["+result[0]+" ,"+result[1]+"]");
        }
        sc.close();
    }
}
