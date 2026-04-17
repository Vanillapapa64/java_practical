package btech2020M2.threadsPrgms;

class JoinDemo extends Thread
{
    public void run()
    {
        for(int i=1; i<=5; i++)
        {
            System.out.println(i+"  "+Thread.currentThread().getName());
        }
    }
}
class JoinDemo1
{  public static void main(String[] args) throws InterruptedException
{
        JoinDemo t1 = new JoinDemo();
        t1.start();
        t1.join();
        for(int i=1; i<=5; i++)
        {
            System.out.println(i+"  "+Thread.currentThread().getName());
        }
    }
    
}