// Write a program to call constructor using this().

import java.util.*;

class Student5{

    String name;
    int ID;

    //default constructor
    Student5(){
        this("Shweta",101); //calling parametrized constructor
        System.out.println("Default Constructor called");
    }

    Student5(String name, int ID){
        this.name = name;
        this.ID=ID;
        System.out.println("Parametrized Constructor Called");
    }

    void display(){
        System.out.println("Name:" + name);
        System.out.println("ID:" + ID);
    }

    public static void main(String[] args){
        Student5 s1 = new Student5();
        s1.display();
    }
}