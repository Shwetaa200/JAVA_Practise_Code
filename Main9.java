// Write a program to demonstrate multiple inheritance using interfaces.

interface Animal{
    void eat();
}
interface Pet{
    void play();
}

class Dog implements Animal,Pet{
    public void eat(){
        System.out.println("Dog eats");
    }
    public void play(){
        System.out.println("Dog is playing");
    }
}

public class Main9{
    public static void main(String[] args){
        Dog d = new Dog();
        d.eat();
        d.play();
    }
}