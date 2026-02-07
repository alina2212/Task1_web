package com.ehu.javacafe.service;

import com.ehu.javacafe.entity.Beverage;
import com.ehu.javacafe.repository.BeverageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
@Scope("prototype")
public class BeverageSelectorRandom implements BeverageSelector {
    private final int amountOfBeverages = new Random().nextInt(3) + 1;

    private final BeverageRepository beverageRepository;

    @Autowired
    public BeverageSelectorRandom(
            @org.springframework.beans.factory.annotation.Qualifier("beverageRepository") BeverageRepository beverageRepository) {
        this.beverageRepository = beverageRepository;
    }

    @Override
    public List<Beverage> selectBeverage() {
        long beverageCount = beverageRepository.getBeverageCount();
        List<Beverage> order = new ArrayList<>();
        for (int i = 0; i < amountOfBeverages; i++) {

            Random random = new Random();
            long randomId = random.nextInt((int) beverageCount) + 1;

            Beverage beverageById = beverageRepository.getBeverageById(randomId);
            if (beverageById != null) {
                order.add(beverageById);
            }
        }
        return order;
    }
}
