package btech2020M1;
public class ThisDemo {
  int rollno;
  String name;
  void display(int rln, String nme) //formal arguments 
  {  rollno = rln;
     name = nme;
  }
   void display1(int rollno, String name)  
  { this.rollno = rollno;
    this.name = name;
  }
    public static void main(String[] args) {
        ThisDemo o = new ThisDemo();
        o.display(13, "Anil");  //actual arguments
        System.out.println("The values are: "+ o.rollno + " and " +o.name);
        
    }
}
