// Write a program demonstrating default and parameterized constructors.

import java.util.*;

class student1
{
    int id;
    String name;

    // Default constructor
    student1(){
        id=0;
        name="Unkown";
        System.out.println("Default Constructor Called");
    }

    // Parameterized Constructor

    student1(int i,String n){
        System.out.println("Parametrized Constructor Called");
        id=i;
        name=n;
    }

    void display(){
        System.out.println("ID=" + id + "  Name=" + name);
    }

    public static void main(String[] args){
        student1 st = new student1();
        st.display(); //Default Constructor

        student1 st1 = new student1(20,"Shweta");
        st1.display(); //Parameterized Constructor
    }
}