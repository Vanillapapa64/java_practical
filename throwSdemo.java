package btech2020M2.exceptionPrgrms;

public class throwSdemo {

    static void demo() throws IllegalAccessException 
    {
        System.out.println("Inside demo method.");
        throw new IllegalAccessException("demo");
    }

    public static void main(String[] args)
        {
            try {
                demo();
            } catch (IllegalAccessException e) {
            System.out.println("caught it");
        }
    }}
//    static void demo()  
//    {try{
//        System.out.println("Inside demo method.");
//        throw new IllegalAccessException("demo");
//    }
//    catch(IllegalAccessException e){System.out.println("Now Again works");}
//    }
//    public static void main(String[] args)
//        {
//                            demo();
//            
//            System.out.println("That was wonderful");
//        }
//    }
