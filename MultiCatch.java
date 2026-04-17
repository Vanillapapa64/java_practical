package btech2020M2.exceptionPrgrms;
public class MultiCatch {
    public static void main(String[] args) {
        try
        {  int a = args.length;
           System.out.println("The value of a :" + a);
           int b =  42/a;
           int c[] = { 8 };
           c[12] = 78;
        }
        catch(ArithmeticException e)
        {  System.out.println("Division by 0:  "  + e);}
        catch(ArrayIndexOutOfBoundsException e)
        {  System.out.println("Array bounds:  "   + e);} 
        catch(Exception e)
        {
            
        }
        finally
        {System.out.println("After try/catch blocks.....");}
    }
  }
