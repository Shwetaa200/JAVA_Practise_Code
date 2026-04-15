// 👉 Create two threads and use join() to ensure one thread completes before the other starts.

import java.util.*;

class MyThread extends Thread{

    public void run(){
        System.out.println("Thread first done!");
    }
}

public class Main1{
    public static void main(String[] args) throws Exception{

    MyThread t1 = new MyThread();
    t1.start();
    t1.join();
    System.out.println("Main after t1");
    }
}