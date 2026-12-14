import java.util.Scanner;


public class BankAccount {
private int accountnumber;
private String accountholdername;
private double balance;

BankAccount(int accountnumber , String  accountholdername, double balance){

this.accountnumber= accountnumber;
this.accountholdername= accountholdername;
this.balance= balance;
}

 public void  deposit(double amount ){
 
if (amount>0){
     balance+= amount;
}
else{
    System.out.println("enter valid amount");
}
    
}
 
 
public  void withdraw(double amount){

     if(amount<=0 ){
System.out.println("negative amount does not valid");
     }
     else if (amount>balance){
        System.out.println("insuffiecient fund");
     }
      else{
        balance-=amount;
      }
     
}
public double  checkbalance(){

return balance;


}

public  void display(){
    System.out.println("accountnumber is: " + accountnumber);
    System.out.println("accountholdername is: " +  accountholdername);
System.out.println("balance is :" +  balance );
}




public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    
BankAccount account = new BankAccount (101, "rocky", 1000);
System.out.println("enter deposit amount");
double depositamount= scanner.nextDouble();
account.deposit(depositamount);

System.out.println("enter withdraw amount");
double withdrawamount= scanner.nextDouble();
account.withdraw(withdrawamount);

account.display();
System.out.println("show current balance balance" + account.checkbalance());

scanner.close();



}

}