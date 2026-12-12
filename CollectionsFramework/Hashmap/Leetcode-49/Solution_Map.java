import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Solution_Map {

    public List<List<String>> groupAnagrams(String[] strs){
        Map<String, List<String>> map = new HashMap<>();

        for(String str : strs){
            char[] chars = str.toCharArray();

            Arrays.sort(chars);
            String key = new String(chars);

            // if(!map.containsKey(key)){
            //     map.put(key, new ArrayList<>());
            // }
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

            Solution_Map sol = new Solution_Map();
            List<List<String>> list = sol.groupAnagrams(strs);
            System.out.println(list);
        }   
        sc.close();
    }
}
