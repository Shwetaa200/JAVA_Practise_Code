// Create a Person class and validate age using setter method.

import java.util.*;

class Person
{
    int age;

    Person(){
        this.age = age;
    }

    public void setage(int age){
        if(age>0){
            this.age = age;
            System.out.println("Age of Person:" + age);

        }
        else{
            System.out.println("Invalid age");
        }
    }

    public static void main(String[] args){
        Person p1 = new Person();
        p1.setage(0);
    }
}