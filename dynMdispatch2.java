package btech2020M1;
class Aa
{ void callme()
  {System.out.println("Inside Aa");}
}
class Bb extends Aa
{ void callme()
  {System.out.println("Inside Bb");}
}
class Cc extends Bb
{ void callme()
  {System.out.println("Inside Cc");}
}
public class dynMdispatch2 {
    public static void main(String[] args) {
        Aa a= new Aa();
        Bb b= new Bb();
        Cc c= new Cc();
        Aa r;
        r = a;
        r.callme();
        r = b;
        r.callme();
        r = c;
        r.callme();
        }
}
