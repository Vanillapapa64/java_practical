package btech2020M2.exceptionPrgrms;

public class throwDemo {

    static void demo() //throws NullPointerException
    {
        System.out.println("Inside demo method.");
        throw new NullPointerException();
    }

    public static void main(String[] args) {
        {
            try {
                demo();
            } catch (NullPointerException e) {
                System.out.println("Caught it    " +e.getMessage());
            }
        }
    }
}
//    public static void main(String[] args) {
//        try
//        { throw new ClassNotFoundException("Hello Students^");}
//        catch(ClassNotFoundException e) {
//                System.out.println("Caught it    " +e.getMessage());
//    }
//}
