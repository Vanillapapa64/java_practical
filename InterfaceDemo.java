package btech2020M1;
interface Area
{ final static float pi=3.14F;
  float compute(float x, float y);
}
class Rectangle implements Area
{ public float compute(float x, float y)
    {  return (x*y);  }
}
class Circle implements Area
{ public float compute(float x, float y)
    {  return (pi*x*y);  }
}
public class InterfaceDemo {
    public static void main(String[] args) {
        Rectangle rect = new Rectangle ();
        Circle cir = new Circle ();
        Area ar;
        ar = rect;
        System.out.println("Area of Rectangle = "+ ar.compute(10,20));
        ar = cir;
        System.out.println("Area of Circle = "+ ar.compute(10,20));
    }
}
interface CB
{ void clb(int param);}

class AB1 implements CB 
{ public void clb(int p)
  {  System.out.println("Inside a version of CB");
     System.out.println("p squared is : "+(p*p));
   }
    public static void main(String[] args) {
        CB ob = new AB1();
        ob.clb(42);
    }
}