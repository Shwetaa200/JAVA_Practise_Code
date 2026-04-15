// Static nested class

class Company{
    static class Employee{
        String name;
        int id;

        Employee(String name,int id){
            this.name = name;
            this.id = id;
        }
        void display(){
            System.out.println("Name of Employee:" + name);
            System.out.println("ID of Employee:" + id);
        }
    }

    public static void main(String[] args){
        Company.Employee obj = new Company.Employee("Shweta",101);
        obj.display();
    }
}