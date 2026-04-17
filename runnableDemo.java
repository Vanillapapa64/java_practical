package btech2020M2.threadsPrgms;
class X implements Runnable //1. Declare the class as implementing "Runnable" interface
{ public void run()         //2. Implement "run()" method
      {  for(int i=1; i<=10; i++)
          { System.out.println("\t I am a ThreadX:  "+i);}
          System.out.println("End of ThreadX");
      }
}
class Y implements Runnable 
{ public void run()         
      {  for(int i=1; i<=10; i++)
          { System.out.println("\t I am a ThreadY:  "+i);}
          System.out.println("End of ThreadY");
      }
}
public class runnableDemo {
    public static void main(String[] args)
    {   X obj = new X();  
        Thread xthrd = new Thread(obj);//3.Create a thread by defining an object i.e
                            //instantiated from "runnable" class as the target of the thread
        Y obj1 = new Y();
        Thread ythrd = new Thread(obj1);
        xthrd.start();       //4.Call the thread's "start()" method to run the thread.
        ythrd.start();  
        System.out.println("End of main thread");  
    }   
}
