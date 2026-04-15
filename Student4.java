// Use this keyword to differentiate instance variables and parameters.

import java.util.*;

class Student4
{
    String name;
    int ID;

    Student4(String name,int ID){
        this.name=name;  //Instance variable
        this.ID=ID;
    }

    void display(){
        System.out.println("Name of Student:"+ name);
        System.out.println("ID of Student:"+ ID );
    }

    public static void main(String[] args){
        Student4 s1 = new Student4("Shweta",20);
        s1.display();
    }
}