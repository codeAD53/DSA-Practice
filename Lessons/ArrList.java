package Lessons;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

public class ArrList {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>(); //ArrayList is decalared in specific
        // List<String> List = new ArrayList<>(); // you can add vector, stack,..
        List<String> list1 = new Vector<>(); //vectors are synchronized
        
        list1.add("add1");
        list1.add("add2");
        list1.add("add3");

        List<String> list3 = new Vector<>();
        list3.addAll(1,list1);
        System.out.println(list1);
        System.out.println(list3);
    }
}
