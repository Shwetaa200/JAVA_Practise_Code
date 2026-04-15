// Create a class Employee with a parameterized constructor to initialize data.
import java.util.*;

class Employee{
    
    String name;
    int Id;
    String com_name;
    int salary;

    Employee(String name,int Id,String com_name,int salary){
        this.name=name;
        this.Id=Id;
        this.com_name=com_name;
        this.salary = salary;
    }
    public void display(){
        System.out.println("Name of Employee:" + name);
        System.out.println("ID of Employee:" + Id);
        System.out.println("Name of Company:" + com_name);
        System.out.println("Salary of Employee:" + salary);
    }
    public static void main(String[] args){
        Employee e1 = new Employee("Shweta",121,"Lenz",50000);
        e1.display();
    }

}