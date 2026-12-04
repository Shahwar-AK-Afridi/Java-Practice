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
        s1.deposit(2000);
        s1.deposit(5000);
        c1.deposit(4000);

        System.out.println(s1.getBalance());
        System.out.println(c1.getBalance());

        s1.withDraw(8950);
        c1.withDraw(9001);

        System.out.println(s1.getBalance());
        System.out.println(c1.getBalance());

        s1.generateReport();
        
    }
}

abstract class BankAccount{

    private double balance;
    private ArrayList<String> transactions;

    public abstract void deposit(double newAmount);
    public abstract void withDraw(double deductAmount);
    
    public BankAccount(){

        this.balance = 0.0;
        this.transactions = new ArrayList<String>();
    }
    
    //Copy Constructor
    public BankAccount(BankAccount other){

        if(other == null){

            this.balance = 0.0;
            this.transactions = new ArrayList<>();
        
        }else{

            this.balance = other.balance;
            this.transactions = new ArrayList<>(other.transactions);
        }
    }

    public double getBalance(){

        return this.balance;
    }

    public void setBalance(double deductAmount){

        this.balance = deductAmount;
    }

    public ArrayList<String> getTransactions(){

        return new ArrayList<>(this.transactions);
    }

    public void recordTransactions(String newTransaction){

        this.transactions.add(newTransaction);
        
    }

    public void generateReport(){

        System.out.println("--- Monthly Bank Statement ---");
    
        if (this.transactions.isEmpty()) {
            System.out.println("No transactions recorded this month.");
        } else {
            for (String record : this.transactions) {
                System.out.println(record);
            }
        }
    
        System.out.println("------------------------------");
        System.out.println("Closing Balance: %.2f".formatted(this.balance));
        System.out.println("------------------------------");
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
        
        String record = "Deposit: %.2f || Total Balance: %.2f".formatted(newAmount, this.getBalance());
        this.recordTransactions(record);

    }

    @Override
    public void withDraw(double deductAmount){

        if(deductAmount <= 0){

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

            String record = "Withdraw: %.2f || Total Balance: %.2f".formatted(deductAmount, this.getBalance());
            this.recordTransactions(record);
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
        
        String record = "Deposit: %.2f || Total Balance: %.2f".formatted(newAmount, this.getBalance());
        this.recordTransactions(record);
    }

    @Override
    public void withDraw(double deductAmount){

        if(deductAmount <= 0){

            System.out.println("Invalid Amount");
            return;
        }

        double diffAmount = this.getBalance() - deductAmount;

        if(diffAmount < -CurrentAccount.OVERDRAFT_LIMIT){

            System.out.println("Low Limit Exceeds Overdraft Limit");
            return;
            
        }else{

            this.setBalance(diffAmount);
            
            String record = "Withdraw: %.2f || Total Balance: %.2f".formatted(deductAmount, this.getBalance());
        this.recordTransactions(record);
        
        }
    }
}
