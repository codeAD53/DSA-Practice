package Lessons;
public class SwitchCase {
    public static void main(String[] args) {
        // int a = 38, b = 9, result;
        // enum c{Add, Sub, Mul, Div};
        // result = switch(c.Mul){
        //     case Add->a+b;
        //     case Sub->a-b;
        //     case Mul->a*b;
        //     case Div->a/b;
        //     default->-1;
        // };
        // System.out.println("Result "+result);

        String s = "Wed";
        String result = switch(s){
            case "Mon", "Tue", "Wed", "Thu", "Fri", "Sat" -> "Working Day";
            default->"Not working day";
        };
        System.out.println(result);

        char ch = 'j';
        switch(ch){
            case 'a','e','i','o','u' -> System.out.println("Vowel");
            default->System.out.println("Not a vowel");
        }

        Object a = "Hello World";
        String result2 = switch(a){
            case Integer I -> "Integer";
            case String S -> "string";
            case null -> "It is null";
            default -> "Unknown";
        };
        System.out.println("Result: "+result2);
    }
}

// import java.io.*;
// import java.util.*;

// public class Solution {

//     public static void main(String[] args) {
//         /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
//         Scanner sc = new Scanner(System.in);
//         String str = sc.nextLine();
//         int count = 0;
//         for(int i = 0;i<str.length();i++){
//             switch(str.charAt(i)){
//                 case 'A','E','I','O','U'->count++;
//                 case 'a','e','i','o','u'->count++;
//                 case ' '->count++;
//                 case (!str.charAt(i))
//             }
            
//         }
//     }
// }


/*
int vowels = 0;
int consonants = 0;
int spaces = 0;

for (int i = 0; i < str.length(); i++) {
    char ch = str.charAt(i);

    switch (ch) {
        case 'A': case 'E': case 'I': case 'O': case 'U':
        case 'a': case 'e': case 'i': case 'o': case 'u':
            vowels++;
            break;

        case ' ':
            spaces++;
            break;

        default:
            if (Character.isLetter(ch)) {
                consonants++;
            }
    }
}

System.out.println(vowels + " " + consonants + " " + spaces);




StringBuilder sb = new StringBuilder(str);

for (int i = sb.length() - 1; i >= 0; i--) {
    char ch = sb.charAt(i);

    if ("AEIOUaeiou".indexOf(ch) != -1) {
        sb.deleteCharAt(i);
    }
}

String result = inpString.replaceAll("[(){}\\[\\]]", "");
System.out.println(result);

System.out.println(sb);




*/