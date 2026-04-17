package btech2020M2.threadsPrgms;
class Pyramid
{  synchronized void draw(char ch)
   { for(int i=0; i<5;i++) 
       { for(int k=0; k<5-i;k++) {System.out.print("  ");}
         for(int j=0;j<=i;j++)  {System.out.print(ch);}
         System.out.println();
       }
   }
}
class LM extends Thread
{  Pyramid p;
   LM(Pyramid q) {p = q;}
   public void run() {p.draw('*');}        
}
class MN extends Thread
{  Pyramid p;
   MN(Pyramid q) {p = q;}
   public void run() {p.draw('#');}        
}
public class syncDemo {
    public static void main(String[] args) {
        Pyramid obj = new Pyramid();
        LM t1 = new LM(obj);
        MN t2 = new MN(obj);
        t1.start();
        t2.start();
    }
}
