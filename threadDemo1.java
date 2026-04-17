package btech2020M2.threadsPrgms;
class A extends Thread
{  public void run()
      {    for(int i=1 ; i<=5; i++ )
        { System.out.println("\t From Thread A: i= " + i);}
          System.out.println("Exit from A");
      }
}
class B extends Thread
{  public void run()
      {    for(int j=1 ; j<=5; j++ )
        { System.out.println("\t From Thread B: j= " + j);}
          System.out.println("Exit from B");
      }
}
class C extends Thread
{  public void run()
      {    for(int k=1 ; k<=5; k++ )
        { System.out.println("\t From Thread C: k= " + k);}
          System.out.println("Exit from C");
      }
}
class threadDemo1 {
    public static void main(String[] args) {
        A t1= new A();  //new born thread
        B t2= new B();
        C t3= new C();
        t1.start();
        
        t2.start();
        t3.start();
//        new A().start();
//        new B().start();
//        new C().start();
//        new A().run();
//        new B().run();
//        new C().run();
//        t1.run();
//        t2.run();
//        t3.run();
    }
}
