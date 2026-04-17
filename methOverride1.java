package btech2020M1;
class AB
{ void show()
   { System.out.println("Hello AB");
   }
}
class CD extends AB
{ void show()
   { System.out.println("Hello CD");
   }
}
public class methOverride1 {
    public static void main(String[] args) {
        CD obj = new CD();
        obj.show();
    }
}
