package com.example.rewards;

import com.example.rewards.repository.TransactionRepository;
import com.example.rewards.service.RewardService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class RewardServiceTest {

    private RewardService rewardService;

    @BeforeEach
    void setup() {
        rewardService = new RewardService(new TransactionRepository());
    }

    @Test
    void testCalculatePoints() {

        int points = rewardService.calculatePoints(120);

        Assertions.assertEquals(90, points);
    }
}