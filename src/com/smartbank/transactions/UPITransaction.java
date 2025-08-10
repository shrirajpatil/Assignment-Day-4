package com.smartbank.transactions;

import com.smartbank.util.Logger;

public class UPITransaction implements TransactionProcessor, Logger {

    @Override
    public void process(double amount) {
        if (TransactionProcessor.validate(amount)) {
            logInfo("UPI Transaction processed: ₹" + amount);
        }
    }

    @Override
    public boolean refund(double amount) {
        if (amount <= 5000) {
            logInfo("UPI Refund Successful: ₹" + amount);
            return true;
        } else {
            logInfo("UPI Refund Failed: Amount exceeds limit");
            return false;
        }
    }
}