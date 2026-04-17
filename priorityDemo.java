package btech2020M2.threadsPrgms;
class AB1 extends Thread
{   public void run()
    { System.out.println("thread AB1 started");
      for(int i=1; i<=4; i++)
      { System.out.println("From Thread AB1: i = "+i);}
        System.out.println("Exit from AB1");
    }
}
class BC2 extends Thread
{   public void run()
    { System.out.println("thread BC2 started");
      for(int j=1; j<=4; j++)
      { System.out.println("From Thread BC2: j = "+j);}
        System.out.println("Exit from BC2");
    }
}
class CD3 extends Thread
{   public void run()
    { System.out.println("thread CD3 started");
      for(int k=1; k<=4; k++)
      { System.out.println("From Thread CD3: k = "+k);}
        System.out.println("Exit from CD3");
    }
}
public class priorityDemo {
    public static void main(String[] args) {
    AB1 t1 = new AB1();
    BC2 t2 = new BC2();
    CD3 t3 = new CD3();
    t1.setPriority(Thread.MIN_PRIORITY);
    t2.setPriority(t1.getPriority()+1);
    t3.setPriority(Thread.MAX_PRIORITY);
    System.out.println("Start thread AB1");
    t1.start();
    System.out.println("Start thread BC2");
    t2.start();
    System.out.println("Start thread CD3");
    t3.start();
    System.out.println("End of main thread");
    }
}
