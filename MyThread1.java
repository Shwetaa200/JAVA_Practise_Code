// 👉 Write a program where a thread prints numbers 1 to 5 with a delay of 1 second using sleep().

import java.util.*;

class MyThread1 extends Thread{

    public void run(){
        try{
        for(int i =1; i<=5; i++){
            System.out.println(i);
            Thread.sleep(1000);
        }
        }
        catch(Exception e){}
    }

    public static void main(String[] args){
        MyThread1 obj = new MyThread1();
        obj.start();
    }
}