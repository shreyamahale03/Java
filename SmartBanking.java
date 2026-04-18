import java.util.*;

interface BankService{
    public void deposit(double Amount);
    public  void withdraw(double Amount);
}
class Account implements BankService{
    int accountNumber;
    String accountHolder;
    double balance;

       Account(int accountNumber, String accountHolder, String balance){
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = Double.parseDouble(balance);
    }
    

    public void deposit(double Amount){
        if(Amount<=0){
            System.out.println("Invalid deposit Amount");
            return;
        }
        else{
            balance+=Amount;
            System.out.println("Amount Deposited:"+Amount);
            System.out.println("New Balance:"+balance);
        }
    }
     public void withdraw(double Amount){
        if(Amount<=0){
            System.out.println("Invalid deposit Amount");
            return;
        }
        else{
            balance-=Amount;
            System.out.println("Amount Withdraw:"+Amount);
            System.out.println("New Balance:"+balance);
        }
    }
    public String generateSummary(){
        StringBuilder sb = new StringBuilder();
        sb.append("-------------Show Bank Details------------");
        sb.append("Account Holder name").append(accountHolder)
        .append("\n").append("AccountNumber: ").append(accountNumber)
        .append("\nAccount Balance: ").append(balance);
        return sb.toString();

    }
     public void showBankdetails() {
        System.out.println("Base Account");
    }
}
class SavingsAccount extends Account implements BankService{
    SavingsAccount(int accNo, String name, String balance) {
        super(accNo, name, balance);
    }
    public void showBankdetails(){
        System.out.println("Savings Account");
    }
        
    public void deposit(double amount){
        if(amount<=0){
        throw new IllegalArgumentException("Invalid Deposit Amount");

    }else{
            balance+=amount;
            
    }
}

    public void deposit(double amount,double bonus){
        if(amount<=0 ||bonus<=0){
        throw new IllegalArgumentException("Invalid Deposit Amount");

    }else{
            balance+=(amount+bonus);
            
    }

}

    public void withdraw(double amount){
        if(amount<=0){
             throw new IllegalArgumentException("Invalid Deposit Amount");

    }else{
            balance-=amount;

        }
    }
}
class CurrentAccount extends Account implements BankService{
    CurrentAccount(int accNo, String name, String balance) {
        super(accNo, name, balance);
    }
    public void showBankdetails(){
        System.out.println("Current Account");
    }
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid deposit amount");
        }
        balance += amount;
    }

    public void deposit(double amount, double bonus) {
        if (amount <= 0 || bonus < 0) {
            throw new IllegalArgumentException("Invalid amount/bonus");
        }
        balance += (amount + bonus);
    }
    public void withdraw(double amount){
        if(amount<=0){
        throw new IllegalArgumentException("Invalid Deposit Amount");

    }else{
            balance-=amount;
            
    }
    
}
}

class SmartBanking{
    public static void main(String args[]){
        Scanner sc =new Scanner(System.in);
        
        try{
            System.out.println("Enter the name");
            String accountHolder=sc.next();

            System.out.println("Enter the Account Number:");
            int accountNumber=sc.nextInt();

            System.out.print("Enter Initial Balance: ");
            double balance = sc.nextDouble();
            int ch;
            Account account = new Account(accountNumber, accountHolder, String.valueOf(balance));
            do{
            System.out.println("Enter the choice:");
            System.out.println("1.deposit\n");
            System.out.println("2.withdraw\n");
            System.out.println("3.exit");
            ch=sc.nextInt();

            switch(ch){
                case 1:
                    System.out.println("Enter the amount you want to deposit");
                    double dep =sc.nextDouble();
                    account.deposit(dep);
                    break;

                case 2:
                    System.out.println("Enter the amount you want to withdraw");
                    double with=sc.nextDouble();
                    account.withdraw(with);
                    break;
                case 3:
                    System.out.println("Exiting...");
                    break;


                default:
                    System.out.println("Invalid choice");
            }
        }while (ch!=3);
        
            System.out.println(account.generateSummary());
        }
        catch(InputMismatchException e){
            System.out.println("Invalid numeric Input");
        }
        catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Something went wrong!");
        }

        
        }
}