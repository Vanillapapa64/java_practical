package btech2020M2.exceptionPrgrms;
import java.lang.Exception;
public class userDefndExcep extends Exception
{
  userDefndExcep()//String message)
     //{ super(message);}
  { System.out.println("I have made this Exception myself");}
        
}
class Test
{    public static void main(String[] args)
      { int x = 5,y = 1000;
        try
          { float z = (float) x/(float) y;
            if(z<0.01)
            { throw new userDefndExcep();}//"This is user defined exception.");}
          }
        catch(userDefndExcep e)
          {  System.out.println("Caught my exception.");
             System.out.println(e);
          }
        }
}