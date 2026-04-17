package btech2020M1;
class A
{   int i,j;
    A(int a,int b)
    { i=a;
      j=b;
    }
    void show()
    { System.out.println("The values i and j are :" +i+ "  "+j);
    }
}
class Z extends A
{   int k;
    Z(int a,int b,int c)
    { super(a,b);
      k=c;
    }
@Override
    void show()
    {   super.show(); 
        System.out.println("The values of k :" +k);
    }
}
public class methOverride {
    public static void main(String[] args) 
       {
        Z subOb = new Z(1,2,3);
        subOb.show();
       }
   }
