
package btech2020M2.exceptionPrgrms;
public class FinallyDemo {
    public static void main(String[] args) {
    
    try
    {
      int c[] = { 8 };
          c[12] = 78;
      System.out.println("This will not be printed");
    } 
    catch(ArithmeticException e)
    { System.out.println("Division by zero");
    }
   finally{ 
    System.out.println("After catch statement");
    }
System.out.println("Please print me");
     }
}
