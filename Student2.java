// Overload a constructor with different parameter lists.

import java.util.*;

class Student2{
    String name;
    int age;
    double marks;

    Student2()
    {
        this.name = "Unkown";
        this.age=0;
        this.marks=0.0;
    }

    Student2(String name,int age){
        this.name=name;
        this.age=age;
        this.marks=0.0;
    }

    Student2(String name,int age,int marks){
        this.name = name;
        this.age = age;
        this.marks = marks;
    }

    void display(){
        System.out.println("Name:" + name);
        System.out.println("Age:" + age);
        System.out.println("Marks" + marks);
        System.out.println("--------------------------");
    }

    public static void main(String[] args)
    {
        Student2 st = new Student2();
        st.display(); //Default Constructor
        Student2 st2 = new Student2("Shweta",20);
        st2.display(); 
        Student2 st3 = new Student2("Shweta",20,90);
        st3.display();
    }
}