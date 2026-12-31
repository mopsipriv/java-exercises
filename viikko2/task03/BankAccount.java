package viikko2.task03;

public class BankAccount {
    private String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double initialBalance){
        this.accountNumber = accountNumber;
        if(initialBalance < 0 ){
            initialBalance = 0;
        }
        balance = initialBalance;
    }

    public boolean deposit(double amount) {
        if(amount <= 0){
            return false;
        }
        else{
            balance = balance + amount;
            return true;
        }
    }

    public boolean withdraw(double amount) {
        if(amount <= 0 || amount > balance){
            return false;
        }
        else{
            balance = balance - amount;
            return true;
        }
    }

    @Override
    public String toString(){
        return "BankAccount{accountNumber='" + accountNumber + "', balance=" + balance + "}";
    }

    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(!(o instanceof BankAccount)) return false;
        BankAccount other = (BankAccount)o;
        return java.util.Objects.equals(this.accountNumber, other.accountNumber);
    }

    public static void main(String[] args) throws Exception{
        BankAccount[] account = {
            new BankAccount("FI00123", 10.0),
            new BankAccount("FI00123", 500.0)
        };
        for (BankAccount a : account) {
            System.out.println("deposit(10): " + a.deposit(10.0));
            System.out.println("deposit(-10): " + a.deposit(-10.0));
            System.out.println("withdraw(1): " + a.withdraw(1.0));
            System.out.println("withdraw(1000): " + a.withdraw(1000.0));
            System.out.println(a);
        }
        System.out.println("equals: " + account[0].equals(account[1]));
    }
}