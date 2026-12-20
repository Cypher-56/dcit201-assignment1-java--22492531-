// Charles Kofi Yeboah Adjapong - 22492531
// Question 1 - Encapsulation;

public class MomoWallet {

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.0;

    public MomoWallet(String ownerName, String phoneNumber, String pin) {

        if (phoneNumber == null || !phoneNumber.matches("0[0-9]{9}")) {
            throw new IllegalArgumentException("Invalid phone number");
        }

        if (pin == null || !pin.matches("[0-9]{4}")) {
            throw new IllegalArgumentException("Invalid pin");
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        balance = 0.0;

    }

    public boolean deposit(double amount) {
        if (amount < 0) {
            return false;
        }

        balance += amount;
        transactionCount++;
        return true;

    }

    public boolean withdraw(double amount, String pin) {
        if (!this.pin.equals(pin)) {
            return false;
        }

        if (amount < 0) {
            return false;
        }

        if (amount > balance) {
            return false;
        }

        if (withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }

        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;

        return true;
    }

    public boolean transfer(MomoWallet to, double amount, String pin) {
        if (to == null || to == this) {
            return false;
        }

        if (!this.withdraw(amount, pin)) {
            return false;
        }

        to.deposit(amount);

        return true;
    }

    public boolean changePin(String oldPin, String newPin) {

        if (!this.pin.equals(oldPin)) {
            return false;
        }

        if (!newPin.matches("[0-9]{4}")) {
            return false;
        }

        this.pin = newPin;

        return true;

    }

    public String getOwnerName() {

        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" +
                phoneNumber.substring(7);
    }

    @Override
    public String toString() {
        return String.format(" %s (%s) : %.2f",
                this.ownerName, this.getMaskedPhone(), this.balance);
    }

}
