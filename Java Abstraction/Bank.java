/*
->Write a Java program to create an abstract class BankAccount with abstract methods deposit() and withdraw(). Create subclasses: SavingsAccount and CurrentAccount that extend the BankAccount class and implement the respective methods to handle deposits and withdrawals for each account type.

->Write a Java program where the "SavingsAccount" subclass prevents withdrawals if the balance falls below a minimum amount.
    
->Write a Java program where the "CurrentAccount" subclass implements an overdraft protection mechanism.
 
->Write a Java program where the "BankAccount" class includes a method to generate a monthly bank statement.

->Write a Java program where the "SavingsAccount" subclass adds a method to calculate interest on the balance.
*/

public class Main{

    public static void main(String args[]){

        SavingsAccount s1 = new SavingsAccount();
        CurrentAccount c1 = new CurrentAccount();
    }
}

abstract class BankAccount{

    private double balance;

   //public abstract void deposit();
   //public abstract void withdraw();
    
    public BankAccount(){

        this.balance = 0.0;
    }
    
    //Copy Constructor
    public BankAccount(BankAccount other){

        //Constructor Chaining
        this();
        
    }

    public double getBalance(){

        return this.balance;
    }

    public void deposit(double newAmount){

        this.balance += newAmount;
    }

    public void withDraw(double deductAmount){

        this.balance -= deductAmount;
    }
}

class SavingsAccount extends BankAccount{

    public SavingsAccount(){

        super();
    }

    public SavingsAccount(SavingsAccount other){

         super(other);   
    }
}

class CurrentAccount extends BankAccount{

    public CurrentAccount(){

        super();
        
    }

    public CurrentAccount(CurrentAccount other){

        super(other);
    }
}
