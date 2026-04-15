// Create a Student class with attributes name, rollNo, and marks. Create objects and display details.

import java.util.*;

class Student{
        String name;
        int rollNo;
        float marks;
        Student(String name,int rollNo, float marks){
            this.name=name;
            this.rollNo=rollNo;
            this.marks=marks;
        }
        public void display(){
            System.out.println("Name:" + name);
            System.out.println("RollNo:" + rollNo);
            System.out.println("Marks:" + marks);
    }

    public static void main(String[] args)
    {
        Student student = new Student("Shweta",20,90.00f);
        student.display();
    }
}