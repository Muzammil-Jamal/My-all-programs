package projects;

public class Account {
    private int accountnumber;
    private String holdername;
    private int pin;
    private double balance;
    public Account(int accountnumber, String holdername, int pin , double balance){
        this.accountnumber = accountnumber;
        this.holdername = holdername;
        this.pin = pin;
        this.balance = balance;
    }
    public int getAccountNumber(){
        return accountnumber;
    }
    public String getHodlerName(){
        return holdername;
    }
    public int getPin(){
        return pin;
    }
    public double getBalance(){
        return balance;
    }
    public void setPin(int pin){
        this.pin = pin;
    }
    public void setBalance(double balance){
        this.balance = balance;
    }
}
