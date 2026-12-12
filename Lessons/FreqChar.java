package Lessons;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class FreqChar {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String s = sc.nextLine();
        
        LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();
        for(int i = 0;i<s.length();i++){
            char ch = s.charAt(i);
            if(map.containsKey(ch)){ //Hello
                map.put(ch,map.get(ch)+1);
            }else{
                map.put(ch,1);
            }
        }
        for(Map.Entry<Character, Integer> e : map.entrySet()){
            System.out.println(e.getKey()+" -> "+e.getValue());
        }

        
    }
}
