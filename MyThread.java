// 👉 Write a program to create a thread by extending Thread class and print numbers from 1 to 5.
// MyThread extends Thread class
// run() method contains the code that the thread will execute
// start() method:
// Creates a new thread
// // Internally calls run()
import java.util.*;
class MyThread extends Thread{
    public void run(){
    for(int i = 1 ; i<=5; i++){
        System.out.println(i);
    }
    }
    public static void main(String[] args){
        MyThread t1 = new MyThread();
        t1.start();
    }
}