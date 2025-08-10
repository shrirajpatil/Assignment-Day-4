package com.smartbank.models;

public class SavingsAccount extends Account {

    public SavingsAccount(String accountNumber, String customerName, double balance) {
        super(accountNumber, customerName, balance);
    }

    @Override
    public double calculateMonthlyInterest() {
        return balance * AccountType.SAVINGS.getInterestRate() / 100 / 12;
    }

    public void applyCashback(String type) {
        System.out.println("Cashback of 1% applied for " + type);
        balance += balance * 0.01;
    }

    public void applyCashback(String type, double percent) {
        System.out.println("Cashback of " + percent + "% applied for " + type);
        balance += balance * (percent / 100);
    }
}