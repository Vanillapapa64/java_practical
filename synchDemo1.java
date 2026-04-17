package btech2020M2.threadsPrgms;
import java.util.Scanner;
class Account
{
    int bal;
    Account(int balance){  bal = balance;}
    boolean isSufficientBalance(int w)
    {
        if(bal>w) return(true);
        else return(false);
    }
    void withdraw(int amt)
    {
        bal = bal-amt;
        System.out.println("Withdrawl money is "+amt);
        System.out.println("Your current balance is "+bal);
    }
}
class Customer extends Thread
{
    String name;
    Account account;
    Customer(Account a, String n){account=a; name=n;}
    public void run()
    {
        Scanner kb = new Scanner(System.in);
        
       synchronized(account)
       {  System.out.println(name+" , want to enter amount to be withdrawn:");
           int wamt = kb.nextInt();
           if(account.isSufficientBalance(wamt))
               { System.out.println(name+" , has withdrawn "+wamt);
                 account.withdraw(wamt);
               }
           else
           System.out.println("Insufficient Balance");
       }
    }
}
public class synchDemo1 {
    public static void main(String[] args) {
        Account a1 = new Account(1000);
        Customer c1 = new Customer(a1,"Eva") ;
        Customer c2 = new Customer(a1,"Eric");
        c1.start();                  //Thread t1= new Thread(c1);
        c2.start();                   //Thread t2= new Thread(c2);
//        t1.start();
//        t2.start();
    }
}
