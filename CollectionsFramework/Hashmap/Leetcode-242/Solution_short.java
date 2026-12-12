
import java.util.HashMap;
import java.util.Scanner;

public class Solution_short {

     public boolean isAnagram(String s, String t) {
          if(s.length() != t.length()){
            return false;
        }
        HashMap<Character, Integer> sMap = new HashMap<>();
        HashMap<Character, Integer> hMap = new HashMap<>();
       
        for(int i = 0; i<s.length(); i++){
            
            sMap.put(s.charAt(i), sMap.getOrDefault(s.charAt(i), 0) + 1);
            hMap.put(t.charAt(i), hMap.getOrDefault(t.charAt(i), 0) + 1);
        }
        return sMap.equals(hMap);
    }
     public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-- > 0){
            String s = sc.nextLine();
            String t = sc.nextLine();

            Solution_short sol = new Solution_short();
            boolean result = sol.isAnagram(s, t);

            System.out.println(result);
        }
        sc.close();
    }
}
