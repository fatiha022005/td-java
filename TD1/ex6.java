public class BankAccount {
    private String iban;
    private long balanceInCents;

    public BankAccount(String iban, long initialBalance) {
        if (iban == null || iban.isBlank()) {
            throw new IllegalArgumentException();
        }
        if (initialBalance < 0) {
            throw new IllegalArgumentException();
        }
        this.iban = iban;
        this.balanceInCents = initialBalance;
    }

    public void deposit(long amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException();
        }
        balanceInCents += amount;
    }

    public void withdraw(long amount) {
        if (amount <= 0 || amount > balanceInCents) {
            throw new IllegalArgumentException();
        }
        balanceInCents -= amount;
    }

    public long getBalanceInCents() {
        return balanceInCents;
    }

    public String getFormattedBalance() {
        long euros = balanceInCents / 100;
        long cents = balanceInCents % 100;
        return euros + "." + (cents < 10 ? "0" : "") + cents + " EUR";
    }
}

public class Main {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("FR1234567890", 10000);
        account.deposit(2500);
        account.withdraw(500);
        System.out.println("Solde en centimes : " + account.getBalanceInCents());
        System.out.println("Solde formaté : " + account.getFormattedBalance());
    }
}
