package btech2020M2.threadsPrgms;

//import static java.lang.Thread.yield;

class A1 extends Thread
{  public void run()
   {    for(int i=1; i<=5; i++)
           { if(i==1)  yield();
               System.out.println("\t From Thread A1: i= " + i);
           }
        System.out.println("Exit from A1");
   }
}
class A2 extends Thread
{  public void run()
   {    for(int i=1; i<=5; i++)
           { System.out.println("\t From Thread A2: i= " + i);
             if(i==3)  stop();
           }
        System.out.println("Exit from A2");
   }
}
class A3 extends Thread
{  public void run()
   {    for(int i=1; i<=5; i++)
           { System.out.println("\t From Thread A3: i= " + i);
             if(i==3)  try {sleep(1000);} catch(Exception e){}
           }
        System.out.println("Exit from A3");
   }
}
public class methodsThread {
    public static void main(String[] args) {
        A1 t1 = new A1();
        A2 t2 = new A2();
        A3 t3 = new A3();
        t1.start();
        t2.start();
        t3.start();
        
    }
}
