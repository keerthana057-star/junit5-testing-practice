class BankAccount {

    int balance = 0;

    void deposit(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException();
        }

        balance += amount;
    }

    void withdraw(int amount) {
        if (amount <= 0 || amount > balance) {
            throw new IllegalArgumentException();
        }

        balance -= amount;
    }

    int getBalance() {
        return balance;
    }
}
