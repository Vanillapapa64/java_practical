package btech2020M1;
abstract class abs
{ void hello()
   { System.out.println("In abs hello");}
  abstract void hi();
 }
public class AbstrDemo extends abs
{  void hi()
   { System.out.println("In abs hi");}
public static void main(String[] args) {
        //abs obj = new abs();
        AbstrDemo obj1 = new AbstrDemo();
        obj1.hello();
        obj1.hi();
   
    }
}
