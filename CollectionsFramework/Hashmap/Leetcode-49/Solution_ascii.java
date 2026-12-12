
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Solution_ascii {

     public List<List<String>> groupAnagrams(String[] strs){
        Map<String, List<String>> map = new HashMap<>();
        
        for(String str : strs){
            int[] count = new int[26];
        for(int i = 0; i < str.length(); i++){
            count[str.charAt(i) - 'a']++;
        }    
        
        StringBuilder sb = new StringBuilder();
        for(int num : count){
            sb.append(num).append("#");
        }
        String key = sb.toString();
        map.putIfAbsent(key, new ArrayList<>());
        map.get(key).add(str);
        }
        return new ArrayList<>(map.values());
    }

    public static void main(String[] args) {
          Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-- > 0){
            int n = sc.nextInt();
            sc.nextLine();
            String[] strs = new String[n];
            for (int i = 0; i < n; i++) {
                strs[i] = sc.nextLine();
            }

            Solution_ascii sol = new Solution_ascii();
            List<List<String>> list = sol.groupAnagrams(strs);
            System.out.println(list);
        }   
        sc.close();
    }
}
