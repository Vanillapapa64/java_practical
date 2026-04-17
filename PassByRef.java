package btech2020M1;
class Test
{    int x,y;
    Test(int a,int b)
    { x=a;
      y=b;
    }
    void swapValues(Test o)
    { int temp;
            temp=o.x;
            o.x=o.y;
            o.y=temp;
    }
}
public class PassByRef {
    public static void main(String[] args) {
        Test ob=new Test(4,6);
        System.out.println("Before swaping x= "+ob.x+" , y="+ob.y);
        ob.swapValues(ob);
        System.out.println("After swaping x= "+ob.x+" , y="+ob.y);
    }
}
