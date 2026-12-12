
import java.util.HashMap;
import java.util.Scanner;

public class Solution_hash {

    public boolean isAnagram(String s, String t){
        if(s.length() != t.length()){
            return false;
        }
        HashMap<Integer, Integer> map = new HashMap<>();
        
        for(int i = 0; i<s.length(); i++){
            int ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for(int i = 0; i<t.length(); i++){
            int ch = t.charAt(i);
            if(!map.containsKey(ch)){
                return false;
            }
            map.put(ch, map.get(ch) - 1);
            if(map.get(ch) == 0){
                map.remove(ch);
            }
        }
        return map.isEmpty();
    }
     public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-- > 0){
            String s = sc.nextLine();
            String t = sc.nextLine();

            Solution_hash sol = new Solution_hash();
            boolean result = sol.isAnagram(s, t);

            System.out.println(result);
        }
        sc.close();
    }
}
