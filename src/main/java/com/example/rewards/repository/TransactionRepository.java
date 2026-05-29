package com.example.rewards.repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.rewards.model.Transaction;

@Repository
public class TransactionRepository {

    public List<Transaction> getTransactions() {

        List<Transaction> transactions = new ArrayList<>();

        transactions.add(new Transaction(1L, 101L, "Rahul", 120.0,
                LocalDate.now().minusMonths(1)));

        transactions.add(new Transaction(2L, 101L, "Rahul", 75.0,
                LocalDate.now().minusMonths(2)));

        transactions.add(new Transaction(3L, 101L, "Rahul", 200.0,
                LocalDate.now().minusMonths(3)));

        transactions.add(new Transaction(4L, 102L, "Amit", 95.0,
                LocalDate.now().minusMonths(1)));

        transactions.add(new Transaction(5L, 102L, "Amit", 130.0,
                LocalDate.now().minusMonths(2)));

        transactions.add(new Transaction(6L, 103L, "Priya", 45.0,
                LocalDate.now().minusMonths(1)));

        transactions.add(new Transaction(7L, 103L, "Priya", 180.0,
                LocalDate.now().minusMonths(2)));

        return transactions;
    }
}