package btech2020M2.threadsPrgms;
//import java.lang.*;
//public class Demo1 {
//
//    public static void main(String[] args) {
//        Thread th = new Thread();// new or born thread
//        th.start(); //runnable state
//    }
//}


class MyThread extends Thread
{
    public void run()
    {
        for(int i=1; i<=10; i++)
        {
            System.out.println(i);
        }
    }
}

class Demo
{    public static void main(String[] args) {
        MyThread o1 = new MyThread();
        MyThread o2 = new MyThread();
        o1.start();
        o2.start();
    }
}