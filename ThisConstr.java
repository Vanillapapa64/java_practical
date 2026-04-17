package btech2020M1;
public class ThisConstr {//Constructor overloading,method overloading,this keyword
    int a, b;
    double c;
    ThisConstr()
    {
        c=0.0;
    }
    ThisConstr(int i, int j)
    {
        this();
        a=i;
        b=j;
    }
    ThisConstr(int i,int j,double k)
    {
        this(i,j);
        c=k;
    }
    void sum()
    {
        System.out.println("Sum of three values= " + (a+b+c));
    }
    public static void main(String[] args) {
        ThisConstr t1 = new ThisConstr();
        t1.sum();
        ThisConstr t2 = new ThisConstr(3,6);
        t2.sum();
        ThisConstr t3 = new ThisConstr(7,2,5);
        t3.sum();
    }
}
