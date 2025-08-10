package com.smartbank.transactions;

import com.smartbank.util.Logger;

public class CardTransaction implements TransactionProcessor, Logger {

    @Override
    public void process(double amount) {
        if (TransactionProcessor.validate(amount)) {
            logInfo("Card Transaction processed: ₹" + amount);
        }
    }

    @Override
    public boolean refund(double amount) {
        if (amount <= 10000) {
            logInfo("Card Refund Successful: ₹" + amount);
            return true;
        } else {
            logInfo("Card Refund Failed: Amount exceeds limit");
            return false;
        }
    }
}