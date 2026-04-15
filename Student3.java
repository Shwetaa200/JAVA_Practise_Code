// Create a class with static variable and static method.

import java.util.*;

class Student3{

    static String college_Name = "AVCOE";

    String name ;

    Student3(String name){
        this.name = name;
    }

    static void display_college(){
        System.out.println("College name is: " + college_Name);
    }

    void display(){
        System.out.println("Name of Student:" + name);
    }

    public static void main(String[] args){
        Student3.display_college();

        Student3 s3 = new Student3("Shweta");
        s3.display();
    }
}