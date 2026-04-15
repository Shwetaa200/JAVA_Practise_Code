// Create multilevel inheritance: Person → Employee → Manager.

import java.util.*;

class Person{
    String name;
    int age;

    void setpersondetail(String name,int age){
        this.name = name;
        this.age = age;
    }
    void displaydetail(){
        System.out.println("Name of the Person:" + name);
        System.out.println("Age of Person:" + age);
    }
}

class Employee extends Person{
    int ID;
    int salary;
    void setempdetails(int ID,int salary){
        this.ID = ID;
        this.salary=salary;
    }
    void displayempdetail(){
        System.out.println("ID of Employee:" + ID);
        System.out.println("Salary of Employee:" + salary);
    }
}

class Manager extends Employee{
    String dep;

    void setmandetail(String dep){
        this.dep = dep;
    }

    void displaymandetail(){
        System.out.println("Department of Manager:" + dep);
    }
}

public class multilevelinheritance{
    public static void main(String[] args){
        Manager m = new Manager();
        System.out.println("***********Information***********");
        m.setpersondetail("Shweta",21);
        m.setempdetails(2012,60000);
        m.setmandetail("COMPUTER");
        m.displaydetail();
        m.displayempdetail();
        m.displaymandetail();
    }
}