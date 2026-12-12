package Lessons;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Hashmap {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1001,"Name1");
        map.put(1003,"Know");
        map.put(1002,"What");
        map.put(1003,"Know");
        map.put(1003,"Know1"); // overiding the data with the prev one if mention duplicate key. No Runtime anc compile errors
        map.put(999,"SayIt");
        map.remove(1003,"Know1"); // for a specified value

        Set<Map.Entry<Integer,String>> entry = map.entrySet();
        for(Map.Entry<Integer, String> e: entry){
            System.out.println(e.getKey()+ " "+e.getValue());
        }
        System.out.println(map.containsKey(1009)); // true or false
        System.out.println(map.containsValue("WHy")); // true or false
        System.out.println(map);
        System.out.println(map.size());
        System.out.println(map.get(1007)); // returns null if not present
    }
}
