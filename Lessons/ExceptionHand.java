package Lessons;
import java.util.Scanner;

public class ExceptionHand {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
         System.out.println("Enter 1st num: ");
        int a = sc.nextInt(); // java.util.InputMismatchException
        
        System.out.println("Enter 2nd num:"); // java.util.NoSuchElementException
        int b = sc.nextInt();

        int result = a + b;
        System.out.println("Result: "+result);
        } catch (Exception e) { // for multiple catch, use specific
            // TODO: handle exception
            e.printStackTrace();
        }
        
        // levelOne();
    }
    // static void levelOne(){
    //     levelTwo();
    // }
    // static void levelTwo(){
    //     levelThree();
    // }
    // static void levelThree(){
    //     try {
    //         int a = 9;
    //         String s = null;
            // System.out.println(s.length()); // NullPointerException - Cannot invoke "String.length()" because "s" is null
            // System.out.println(a/0);
        // } catch (Exception e) { //General exceptions- handles all exceptions, so need to to write more than one catch block for general
        //     System.out.println("Some exception occurs");
        //  }
        
        // catch(ArithmeticException e){ //specialized exceptions
        //     System.out.println("Arithmetic Exception"+e);
        // }
        // catch(NullPointerException e){
        //     System.out.println("Null POinter Exception"+e);
        // }
    // }
}
