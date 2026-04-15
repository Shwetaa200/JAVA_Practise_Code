// Member Inner class

class Car1{
    String brand;

    Car1(String brand){
        this.brand = brand;
    }

    class Engine{

        void show(){
            System.out.println("Brand of engine of the car:" + brand);
        }
    }

    public static void main(String[] args){
        Car1 c1 = new Car1("BMW");
        Car1.Engine c2= c1.new Engine();
        c2.show();
    }
}