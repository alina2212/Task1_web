package com.ehu.javacafe;

import com.ehu.javacafe.entity.Beverage;
import com.ehu.javacafe.service.BeverageHistoryService;
import com.ehu.javacafe.service.BeverageSelector;
import com.ehu.javacafe.service.DailyBeverageDiscountService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

public class MainAnnotation {
    private static final Logger logger = LoggerFactory.getLogger(MainAnnotation.class);

    public static void main(String[] args) throws InterruptedException {
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext();
        ctx.scan("com.ehu.javacafe");
        ctx.refresh();

        logger.info("--- Application Context Initialized ---");


        BeverageSelector selector1 = ctx.getBean(BeverageSelector.class);
        BeverageSelector selector2 = ctx.getBean(BeverageSelector.class);
        logger.info("Selector 1: {}", selector1);
        logger.info("Selector 2: {}", selector2);
        logger.info("Are selectors same instance? {}", (selector1 == selector2));


        List<Beverage> beverages = selector1.selectBeverage();
        logger.info("Selected Beverages: {}", beverages);

        BeverageHistoryService historyService = ctx.getBean(BeverageHistoryService.class);
        historyService.logSelection("User selected " + beverages.size() + " beverages.");


        logger.info("Waiting 3 seconds before requesting Lazy Service...");
        Thread.sleep(3000);
        DailyBeverageDiscountService discountService = ctx.getBean(DailyBeverageDiscountService.class);
        logger.info("Discount Service: {}", discountService.getDailyDiscount());

        ctx.close();
        logger.info("--- Application Context Closed ---");
    }
}
