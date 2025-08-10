package com.smartbank.main;

import com.smartbank.models.*;
import com.smartbank.transactions.*;
import com.smartbank.util.*;

import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static final String BANK_NAME = "SmartBank";
    public static final String IFSC_CODE = "SMRT0001234";

    public static void main(String[] args) {

        System.out.println("Welcome to " + BANK_NAME + " [" + IFSC_CODE + "]");

        Account acc = new SavingsAccount("12345", "Alice", 10000);
        acc.printAccountDetails();

        if (acc instanceof SavingsAccount) {
            ((SavingsAccount) acc).applyCashback("Grocery", 5);
        }

        InterestCalculator si = (p, r, y) -> (p * r * y) / 100;
        InterestCalculator ci = (p, r, y) -> p * Math.pow(1 + r / 100, y) - p;

        System.out.println("Simple Interest: ₹" + si.calculate(10000, 5, 2));
        System.out.println("Compound Interest: ₹" + ci.calculate(10000, 5, 2));


        AccountType type = AccountType.SAVINGS;
        switch (type) {
            case SAVINGS:
                System.out.println("SAVINGS: Higher interest rate.");
                break;
            case CURRENT:
                System.out.println("CURRENT: Business friendly.");
                break;
            case LOAN:
                System.out.println("LOAN: For loan repayments.");
                break;
        }

        System.out.println("\nAvailable Account Types:");
        for (AccountType t : AccountType.values()) {
            System.out.println(t + " - Interest: " + t.getInterestRate() + "%");
        }


        Utility.printMessages(
                "Your account is active.",
                "Enjoy cashback on every spend!",
                "Interest is calculated monthly."
        );

        List<TransactionProcessor> transactions = new ArrayList<>();
        transactions.add(new UPITransaction());
        transactions.add(new CardTransaction());
        transactions.add(new UPITransaction());

        List<String> successfulRefunds = transactions.stream()
                .filter(t -> t.refund(2000))
                .map(t -> t.getClass().getSimpleName())
                .collect(Collectors.toList());

        System.out.println("\nSuccessful Refunds: " + successfulRefunds);

        long upiCount = transactions.stream()
                .filter(t -> t instanceof UPITransaction)
                .count();

        System.out.println("UPITransaction count: " + upiCount);

        System.out.println("\nAll Transaction Types (Sorted):");
        transactions.stream()
                .map(t -> t.getClass().getSimpleName())
                .sorted()
                .forEach(System.out::println);
    }
}