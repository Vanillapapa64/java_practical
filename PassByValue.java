package btech2020M1;
public class PassByValue {
    public static void main(String[] args) {
        int n=9;
        System.out.println("The value of n before increment =  "+n);
        increment(n);
        System.out.println("The value of n after increment =  "+n);
    }
        static void increment(int i)
        {   i=i+10;
            System.out.println("New incremented value = "+i);
        }
    }
  