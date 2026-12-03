class BankAccount
{
    private String accountHolder;
    private double balance;

    public BankAccount()
    {
        accountHolder = "default.Unknown";
        balance = 0.00;
    }


    public BankAccount(String accountHolder, double balance)
    {
        this.accountHolder = accountHolder;
        this.balance = balance; 
    }


    public String getAcc()
    {
        return accountHolder;
    }


    public void setAcc(String accountHolder)
    {
        this.accountHolder = accountHolder;
    }


    public double getBalance()
    {
        return balance;
    }


    public void setBalance(double balance)
    {
        this.balance = balance;
        if(balance < 0 )
        {
            System.out.println("ERROR. entered value cannot be calculated.");
            balance = 0;
        }
    }
}


public class bank
{
    public static void main(final String a[])
    {
        BankAccount acc1 = new BankAccount();
        //acc1.setAcc("Youssef");
        //acc1.setBalance(1234.56);

        System.out.println("");
        System.out.println("_____Bank of Dacula_____");
        System.out.println("");
        System.out.println("--- Account ---");
        System.out.print("Accound Holder: ");
        System.out.println(acc1.getAcc());
        System.out.print("Balance: ");
        System.out.println(acc1.getBalance());
        System.out.println("--- Updated Balance ---");
        System.out.println("Updating " + acc1.getAcc() + "'s balance. New balance is $" + acc1.getBalance());
        System.out.println("New balance" + acc1.getBalance());
        
    }
}