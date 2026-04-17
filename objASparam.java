package btech2020M1;
public class objASparam {
   int a, b;
   objASparam(int i, int j)
   { a=i;
     b=j;
   }
   boolean chk(objASparam o)
   {  if(o.a==a && o.b==b) return true;
      else return false;
   }
    public static void main(String[] args) {
        objASparam ob1 = new objASparam(100,22);
        objASparam ob2 = new objASparam(100,22);
        objASparam ob3 = new objASparam(50,58);
        System.out.println("is ob1 equal to ob2:" + ob1.chk(ob2));
        System.out.println("is ob1 equal to ob3:" + ob1.chk(ob3));
    }
  }
