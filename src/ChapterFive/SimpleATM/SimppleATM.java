package ChapterFive.SimpleATM;

public class SimppleATM {
    private String name;
    private double accountBalance;
    private double withdraw;
    private double deposit;

    public void setAccountBalance( double accountBalance){
        accountBalance = deposit - withdraw;
    }

    public double getAccountBalance() {
        return accountBalance;
    }

    public double getWithdraw() {
        return withdraw;
    }
}
