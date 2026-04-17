package btech2020M1;
class Pt
{ void meth()
    {System.out.println("Method Parent");}
}
class Ch extends Pt
{ void meth()
    {System.out.println("Method Child");}
}
public class dynMdispatch1 {
    public static void main(String[] args) 
    {    Pt obj = new Ch();
         obj.meth();  
    }
   }
