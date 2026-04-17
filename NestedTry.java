package btech2020M2.exceptionPrgrms;

public class NestedTry {

    public static void main(String[] args) {
        try {
            int a = args.length;
            int b = 42 / a;
            System.out.println("The value of a :" + a);
            try {
                if (a == 1) {
                    a = a / (a - a);
                }
                if (a == 2) {
                    int c[] = {1};
                    c[33] = 99;
                }
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Exception of Array bounds:" + e);
            }
        } catch (ArithmeticException e) {
            System.out.println("Division by zero:" + e);
        }
    }
}
