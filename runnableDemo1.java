package btech2020M2.threadsPrgms;
class Hello1 implements Runnable
{  public void run()  
    {   for(int i=1;i<=5;i++)
           { System.out.println("Hello"); 
           //try { Thread.sleep(1000);} catch(Exception e){}
           }
    }
}
class Hi1 implements Runnable
{  public void run()
    {   for(int i=1;i<=5;i++)
           { System.out.println("Hi");
          // try { Thread.sleep(1000);} catch(Exception e){}
           }
    }
}
public class runnableDemo1 {
    public static void main(String[] args) {
        Hi1 obj = new Hi1();
        Hello1 objj = new Hello1();
        Thread t1 = new Thread(obj);
        Thread t2 = new Thread(objj);
        //System.out.println(t1.getPriority());
        t1.start();
        t2.start();
        //System.out.println("Bye Main");
}
}

