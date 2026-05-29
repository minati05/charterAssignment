package com.example.rewards.service;

import java.time.format.TextStyle;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.rewards.model.RewardResponse;
import com.example.rewards.model.Transaction;
import com.example.rewards.repository.TransactionRepository;

@Service
public class RewardService {

    private final TransactionRepository repository;

    public RewardService(TransactionRepository repository) {
        this.repository = repository;
    }

      public List<RewardResponse> calculateRewards() {

        List<Transaction> transactions = repository.getTransactions();

        Map<Long, List<Transaction>> customerTransactions =
                transactions.stream()
                        .collect(Collectors.groupingBy(Transaction::getCustomerId));

        return customerTransactions.entrySet()
                .stream()
                .map(entry -> {

                    Long customerId = entry.getKey();
                    List<Transaction> txns = entry.getValue();

                    String customerName = txns.get(0).getCustomerName();

                    Map<String, Integer> monthlyRewards = new HashMap<>();

                    int totalRewards = 0;

                    for (Transaction txn : txns) {
                    	System.out.println("=================");
                    	System.out.println(txn);


                        int points = calculatePoints(txn.getAmount());

                        String month = txn.getTransactionDate()
                                .getMonth()
                                .getDisplayName(TextStyle.FULL, Locale.ENGLISH);

                        monthlyRewards.put(month,
                                monthlyRewards.getOrDefault(month, 0) + points);

                        totalRewards += points;
                    }

                    return new RewardResponse(
                            customerId,
                            customerName,
                            monthlyRewards,
                            totalRewards
                    );
                })
                .collect(Collectors.toList());
    }

    public int calculatePoints(double amount) {

        int points = 0;

        if (amount > 100) {
            points += (int) ((amount - 100) * 2);
            points += 50;
        } else if (amount > 50) {
            points += (int) (amount - 50);
        }

        return points;
    }
}