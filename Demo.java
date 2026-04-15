// Demonstrate static block execution.

import java.util.*;

class Demo{

    static{
        System.out.println("Static Block is Executed");
    }

    Demo(){
        System.out.println("Constructor Called");
    }

    public static void main(String[] args){
        System.out.println("Main method executed");

        Demo d1 = new Demo();

    }
}