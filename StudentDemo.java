package btech2020M1;
class Student
{ double phy,math,chem;
  Student(double phy, double math, double chem)
  {
  this.phy=phy;
  this.math=math;
  this.chem=chem;
  }
  Student marksIncr()
  {
   Student temp=new Student(phy+10,math+10,chem+10);
   return temp;
  }
  double percentage()
  {
      double percent;
      percent=(phy+chem+math)/300*100;
      return percent;
  }
}
public class StudentDemo {
    public static void main(String[] args) {
        Student ob1,ob2;
        ob1=new Student(65,60,70);
        System.out.println("The Percentage is   " + ob1.percentage());
        ob2=ob1.marksIncr();
        System.out.println("The Percentage is   " + ob2.percentage());
    }
}
