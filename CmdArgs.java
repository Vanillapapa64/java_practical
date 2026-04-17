
package btech2020M1;

public class CmdArgs {

    public static void main(String[] args) {
       int count, i= 0;
       count = args.length;
       String str;
       System.out.println("The number of arguments = "+ count);
        while(i<count)
        {  str = args[i];
            i=i+1;
            System.out.println(i +":"+ "Java is " + str +"!");
        }
    }
    
}
