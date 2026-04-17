package btech2020M2.exceptionPrgrms;

public class throwDemo1 {

    static void demo() {
        try {
            throw new NullPointerException("demo");
        } catch (NullPointerException e) {
            System.out.println("Caught it inside demo  " +e.getMessage());
            throw e; //comment it out if u need to call demo() directly in psvm
        }
    }

    public static void main(String[] args) {
        { //demo(); // uncomment for avoiding rethrowing  
            try {
                demo();
            } catch (NullPointerException e) {
                System.out.println("ReCaught it");
            }
        }
    }
}
