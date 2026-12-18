package my_tenth_home_task_1;

public class SimpleAccount extends Account {

    public SimpleAccount() {
        this.balance = 0;
    }

    @Override
    public boolean add(long amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        return true;
    }

    @Override
    public boolean pay(long amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }
}

