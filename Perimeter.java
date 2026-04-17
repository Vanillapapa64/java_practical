package btech2020M1;


public class Perimeter {
    int length;
    int breadth;
    Perimeter() 
    {
        length =0;
        breadth = 0;
        
    }
    Perimeter(int x, int y)
    {
        length = x;
        breadth = y;
    }
    void cal()
    {   int pCal;
        pCal= 2*(length+breadth);
        System.out.println("The perimeter is :" + pCal);
    }
}

class Example
{
    public static void main(String[] args) {
        Perimeter p1= new Perimeter();
        Perimeter p2= new Perimeter(5,10);
        p1.cal();
        p2.cal();
        
    }
}