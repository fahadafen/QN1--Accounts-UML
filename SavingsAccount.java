public class SavingsAccount extends Account {

    // Private attribute
    private double rate;

    // Constructor
    public SavingsAccount(String accountNo, double opening, double rate) {
        super(accountNo, opening);
        this.rate = rate;
    }

    // Withdraw method
    @Override
    public boolean withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }

    // Add interest
    public void addInterest() {
        balance += balance * (rate / 100);
    }
}