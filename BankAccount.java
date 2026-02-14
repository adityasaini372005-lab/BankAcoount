interface BankOperations{
    double getBalance();
    void deposit(double amount);
    void withdraw(double amount);
}
class BankAccount implements BankOperations{
    private String accoundHolderName;
    private String bankName;
    private double accountBalance;
     public  BankAccount(String accoundHolderName,String bankName,double initialBalance){
       this.accoundHolderName=accoundHolderName;
       this.bankName=bankName;
       this.accountBalance=initialBalance;
     }
     public double getBalance(){
        return accountBalance;
     }
     public void deposit(double amount){
        if(amount>0){
            accountBalance +=amount;
            System.out.println("Deposited ₹" + amount + " into " + bankName + " account of " + accountHolderName);
        }else{
            System.out.println("invalid deposte amount");
        }
     }
     public void withdraw(double amount) {
        if (amount > 0 && amount <= accountBalance) {
            accountBalance -= amount;
            System.out.println("Withdrew ₹" + amount + " from " + bankName + " account of " + accountHolderName);
        } else {
            System.out.println("Invalid withdrawal amount or insufficient balance!");
        }
    }
      public void displayDetails() {
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Bank Name: " + bankName);
        System.out.println("Current Balance: ₹" + accountBalance);
        System.out.println("-----------------------------");
    }
}
public class Main{
    public static void main(String[] args) {

        // Create 3 bank accounts
        BankAccount acc1 = new BankAccount("Alice", "ICICI", 5000);
        BankAccount acc2 = new BankAccount("Bob", "HDFC", 10000);
        BankAccount acc3 = new BankAccount("Charlie", "SBI", 8000);
        acc1.deposit(2000);
        acc1.withdraw(1500);

        acc2.deposit(3000);
        acc2.withdraw(12000); // should show insufficient balance

        acc3.deposit(1000);
        acc3.withdraw(2000);

        // Display final balances
        System.out.println("\n--- Final Account Details ---");
        acc1.displayDetails();
        acc2.displayDetails();
        acc3.displayDetails();
    }

} 