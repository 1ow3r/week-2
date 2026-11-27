public class Main {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("123456789", 10000.0);
        System.out.println("Начальный баланс: " + account.getBalance());
        
        account.deposit(2000.0);
        System.out.println("После пополнения (+2000): " + account.getBalance());
        
        account.withdraw(14000.0);
        System.out.println("После попытки снять 14000: " + account.getBalance());
        
        account.withdraw(3000.0);
        System.out.println("После снятия 3000: " + account.getBalance());
    }
}

class BankAccount {
    private String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Ошибка: Недостаточно средств для снятия " + amount);
        }
    }

    public double getBalance() { return balance; }
}