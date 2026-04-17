package btech2020M1;
class parent
{ int x;
  parent(int a)
     { x=a;}
    void display()
    { System.out.println("Parent x =  "+x);
    }
}
class child extends parent
{ int y;
  child(int a,int b)
  { super(a);
    y=b;
  }
    void display()
    {   super.display();
        System.out.println("Child y =   "+y);
    }
}
public class supUse {
    public static void main(String[] args) {
        child obj= new child(23,78);
        obj.display();
    }
}
