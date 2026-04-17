package btech2020M1;
public class ArrDemo {
    public static void main(String[] args) {
      int num[] = new int[5];
      int num1[]={23,34,45,56,78};
      int intArray[];
      intArray = new int[5];  
      intArray[0]=71;
      intArray[1]=51;
      intArray[2]=84;
      intArray[3]=23;
      intArray[4]=16;
      for(int k=0;k<=4;k++)
      { 
          if(num1[k]>50 && num1[k]<100)
          {System.out.println("The selected value is "+ num1[k]);}
      } 
      for(int k:num1)
      {
          if(k>50 && k<100)
          {System.out.println("The selected value is "+k);}
      }
    }


  
    
    
    
}
