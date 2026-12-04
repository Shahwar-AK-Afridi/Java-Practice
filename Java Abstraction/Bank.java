/*
->Write a Java program to create an abstract class BankAccount with abstract methods deposit() and withdraw(). Create subclasses: SavingsAccount and CurrentAccount that extend the BankAccount class and implement the respective methods to handle deposits and withdrawals for each account type.

->Write a Java program where the "SavingsAccount" subclass prevents withdrawals if the balance falls below a minimum amount.
    
->Write a Java program where the "CurrentAccount" subclass implements an overdraft protection mechanism.
 
->Write a Java program where the "BankAccount" class includes a method to generate a monthly bank statement.

->Write a Java program where the "SavingsAccount" subclass adds a method to calculate interest on the balance.
*/
import java.util.*;
public class Main{

    public static void main(String args[]){

        SavingsAccount s1 = new SavingsAccount();
        CurrentAccount c1 = new CurrentAccount();

        s1.deposit(9000);
        c1.deposit(4000);

        System.out.println(s1.getBalance());
        System.out.println(c1.getBalance());

        s1.withDraw(8950);
        c1.withDraw(9001);

        System.out.println(s1.getBalance());
        System.out.println(c1.getBalance());
        
    }
}

abstract class BankAccount{

    private double balance;
    private ArrayList<Double> transactions;

    public abstract void deposit(double newAmount);
    public abstract void withDraw(double deductAmount);
    
    public BankAccount(){

        this.balance = 0.0;
        this.transactions = new ArrayList<Double>();
    }
    
    //Copy Constructor
    public BankAccount(BankAccount other){

        this.balance = other.balance;
        
    }

    public double getBalance(){

        return this.balance;
    }

    public void setBalance(double deductAmount){

        this.balance = deductAmount;
    }

    public ArrayList getTransactions(){

        return new ArrayList<>(this.transactions);
    }

    public void recordTransactions(double newTransaction){

        if(newTransaction < 0){

            System.out.println("Invalid Amount");
            return;
        
        }else{
            
            this.transactions.add(newTransaction);
        
        }
    }

}

class SavingsAccount extends BankAccount{

    public SavingsAccount(){

        super();
    }

    public SavingsAccount(SavingsAccount other){

         super(other);   
    }

    @Override
    public void deposit(double newAmount){

        if(newAmount <= 0){

            System.out.println("Invalid Amount");
            return;
        }

        double newBalance = this.getBalance() + newAmount;
        this.setBalance(newBalance);

    }

    @Override
    public void withDraw(double deductAmount){

        if(deductAmount < 0){

            System.out.println("Invalid Amount");
            return;
        }

        double diffAmount = this.getBalance() - deductAmount;

        if(diffAmount < 0){

            System.out.println("Low Balance");
            return;
        }

        if(diffAmount < 100.0){

            System.out.println("Sorry Low Balance");
        
        }else{
            
            this.setBalance(diffAmount);
        }
    }
}

class CurrentAccount extends BankAccount{

    public static final double OVERDRAFT_LIMIT = 5000;

    public CurrentAccount(){

        super();
        
    }

    public CurrentAccount(CurrentAccount other){

        super(other);
    }

    @Override
    public void deposit(double newAmount){

        if(newAmount <= 0){

            System.out.println("Invalid Amount");
            return;
        }

        double newBalance = this.getBalance() + newAmount;
        this.setBalance(newBalance);
    }

    @Override
    public void withDraw(double deductAmount){

        if(deductAmount < 0){

            System.out.println("Invalid Amount");
            return;
        }

        double diffAmount = this.getBalance() - deductAmount;

        if(diffAmount < -CurrentAccount.OVERDRAFT_LIMIT){

            System.out.println("Low Limit Exceeds Overdraft Limit");
            return;
            
        }else{

            this.setBalance(diffAmount);
        
        }
    }
}
