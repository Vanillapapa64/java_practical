package btech2020M1;
public class InherDemo {
    int i, j;
    void showij()
    {
        System.out.println("i and j :  "+i +"   " + j);
    }
}
class B extends InherDemo {
    int k; 
    void showk()
    {
        System.out.println("k :   "+ k);
    }
    void sum()
    {
        System.out.println("i+j+k  : " + (i+j+k));
    }
    public static void main(String[] args) {
        InherDemo superOb=new InherDemo();
        B subOb=new B();
        superOb.i=10;
        superOb.j=20;
        System.out.println("Contents of superOb : ");
        superOb.showij();
        subOb.i=7;
        subOb.j=8;
        subOb.k=9;
        System.out.println("Contents of subOb :  ");
        subOb.showij();
        subOb.showk();
        System.out.println("Sum of i,j,k in subOb :  ");
        subOb.sum();
    }
}
