package com.ehu.javacafe.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.time.LocalTime;

@Service
@Lazy
public class DailyBeverageDiscountService {
    private static final Logger logger = LoggerFactory.getLogger(DailyBeverageDiscountService.class);

    @PostConstruct
    public void init() {
        logger.info("DailyBeverageDiscountService initialized at {}", LocalTime.now());
    }

    public String getDailyDiscount() {
        return "20% off on all Lattes!";
    }
}
