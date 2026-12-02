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

        s1.deposit(9000);
        c1.deposit(4000);

        System.out.println(s1.getBalance());
        System.out.println(c1.getBalance());

        s1.withDraw(8600);
        c1.withDraw(500);

        System.out.println(s1.getBalance());
        System.out.println(c1.getBalance());
        
    }
}

abstract class BankAccount{

    private double balance;

    public abstract void deposit(double newAmount);
    public abstract void withDraw(double deductAmount);
    
    public BankAccount(){

        this.balance = 0.0;
    }
    
    //Copy Constructor
    public BankAccount(BankAccount other){

        //Constructor Chaining
        this();
        this.balance = other.balance;
        
    }

    public double getBalance(){

        return this.balance;
    }

    public void setBalance(double deductAmount){

        this.balance = deductAmount;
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

        double newBalance = this.getBalance() + newAmount;
        this.setBalance(newBalance);

    }

    @Override
    public void withDraw(double deductAmount){

        double currentBalance = this.getBalance();
        if(currentBalance <= 100.0){

            System.out.println("Sorry Low Balance");
        
        }else{
            
            double newBalance = this.getBalance() - deductAmount;
            this.setBalance(newBalance);
        }
    }
}

class CurrentAccount extends BankAccount{

    public CurrentAccount(){

        super();
        
    }

    public CurrentAccount(CurrentAccount other){

        super(other);
    }

    @Override
    public void deposit(double newAmount){

        double newBalance = this.getBalance() + newAmount;
        this.setBalance(newBalance);
    }

    @Override
    public void withDraw(double deductAmount){

        double newBalance = this.getBalance() - deductAmount;
        this.setBalance(newBalance);
    }
}
