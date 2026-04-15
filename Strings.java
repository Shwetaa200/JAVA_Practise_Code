// Strings are immutable in java
import java.util.*;
class Strings{
    public static void main(String[] args)
    {
        // Scanner sc = new Scanner(System.in);
        // String ch = sc.next(); //for printing only one word ex.Tony Stark then only print Tony
        // System.out.println(ch);

        // String ch1 = sc.nextLine(); //Printing all words with space
        // System.out.print(ch1);

        // Printh length of the String

        String Firstname = "Shweta";
        String Lastname = "Date";
        String Fullname = Firstname + " " + Lastname;
        System.out.println(Fullname);

        System.out.println("Length of String:" + Fullname.length());

        // Access characters from string

        for(int i =0;i<Fullname.length();i++){
            System.out.println(Fullname.charAt(i) + " ");
        }

        // Compare Two Strings
        // Do not chaeck equality with == operator

        String name1 = "Gaurav";
        String name2 = "Gaurav";

        if(name1.equals(name2)){
            System.out.println("They are Same");
        }
        else{
            System.out.println("They are not Same");
        }

        // Substring

        String name = "KaranDate";

        System.out.println(name.substring(0,5));

        // ParseInt Method of Integer class

        String str = "123";
        int number = Integer.parseInt(str);
        System.out.println(number);


        // Tostring Method

        int number1 = 123;
        String str1 = Integer.toString(number1);
        System.out.println(str1);
    }
}