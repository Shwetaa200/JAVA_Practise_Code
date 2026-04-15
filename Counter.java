// Write a program to count number of objects using static variable.

import java.util.*;

class Counter{

    static int count = 0;

    Counter(){
        count++;
    }

    static void displaycount(){
        System.out.println("Object created:" + count);
    }

    public static void main(String[] args){

        Counter c1 = new Counter();
        Counter c2 = new Counter();
        Counter c3 = new Counter();
        Counter c4 = new Counter();

        Counter.displaycount();

    }
}