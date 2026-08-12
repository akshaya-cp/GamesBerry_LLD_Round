package m1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Wallet {
    private final int playerID;
    private int coinBalance;
    private final List<String> transactionHistory = new ArrayList<String>();

    public Wallet(int playerID, int amount) {
        if(amount <= 0){
            throw new IllegalArgumentException("Amount cannot be negative or 0");
        }
        this.playerID = playerID;
        this.coinBalance = amount;
    }

    public void credit(int amount) {
        if(amount <= 0){
            throw new IllegalArgumentException("Amount cannot be negative or 0");
        }

        coinBalance += amount;
        transactionHistory.add("Credit: " + amount + "by " + playerID );
    }

    public void debit(int amount) {
        if(amount <= 0){
            throw new IllegalArgumentException("Amount cannot be negative or 0");
        }
        if(amount > coinBalance){
            throw new InsufficientBalanceException("Insufficient balance: have " + coinBalance + ", tried to debit " + amount);
        }

        coinBalance -= amount;
        transactionHistory.add("Debit: " + amount + "by " + playerID );
    }

    public int getBalance() {
        return coinBalance;
    }

    public List<String> getHistory() {
        return Collections.unmodifiableList(transactionHistory);
    }
}



