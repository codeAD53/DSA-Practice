
import java.util.Scanner;



public class Solution_Ascii {

    public boolean isAnagram(String s, String t){
        if(s.length() != t.length()){
            return false;
        }

        int[] count = new int[26];
        for(int i = 0; i<s.length(); i++){
            count[s.charAt(i) - 'a'] += 1;
        }

        for(int i = 0;i < t.length(); i++){
            if(count[t.charAt(i) - 'a'] == 0){
                return false;
            }
            count[t.charAt(i) - 'a'] -= 1;
        }
        return true;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-- > 0){
            String s = sc.nextLine();
            String t = sc.nextLine();

            Solution_Ascii sol = new Solution_Ascii();
            boolean result = sol.isAnagram(s, t);

            System.out.println(result);
        }
        sc.close();
    }
}
