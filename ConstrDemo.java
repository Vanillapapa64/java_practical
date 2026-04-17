package btech2020M1;
public class ConstrDemo {
   int length, breadth;
   ConstrDemo()
   { length = breadth =0;
   }
   ConstrDemo(int x, int y)
   { length =x;
     breadth =y;
   }
    public static void main(String[] args) {
        ConstrDemo o1= new ConstrDemo();
        System.out.println("The length and breadth of default constructor:" + o1.length + "   " + o1.breadth );
        ConstrDemo o2= new ConstrDemo(5,10);
        System.out.println("The length and breadth of parameterized constructor:" + o2.length + "   " + o2.breadth );
    }
}
