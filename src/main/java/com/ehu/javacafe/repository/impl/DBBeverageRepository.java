package com.ehu.javacafe.repository.impl;

import com.ehu.javacafe.entity.Beverage;
import com.ehu.javacafe.repository.BeverageCrudRepository;
import com.ehu.javacafe.repository.BeverageRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class DBBeverageRepository implements BeverageRepository {

    private static final Logger logger = LoggerFactory.getLogger(DBBeverageRepository.class);

    private final List<Beverage> beverages = new ArrayList<>();
   /* @Override
    public List<Beverage> getAllBeverages() {
        List<Beverage> beverages = new ArrayList<>();
        beverageCrudRepository.findAll().forEach(beverages::add);
        return beverages;
    }

    @Override
    public boolean addBeverage(Beverage beverage) {
        beverageCrudRepository.save(beverage);
        return true;
    }

    @Override
    public Beverage deleteBeverage(long id) {
        Optional<Beverage> beverage = beverageCrudRepository.findById(id);
        beverage.ifPresent(b -> beverageCrudRepository.deleteById(id));
        return beverage.orElse(null);
    }

    @Override
    public Beverage getBeverageById(long id) {
        return beverageCrudRepository.findById(id).orElse(null);
    }

    @Override
    public long getBeverageCount() {
        return beverageCrudRepository.count();
    }
}*/
   @Override
   public List<Beverage> getAllBeverages() {
       return new ArrayList<>(beverages);
   }

    @Override
    public boolean addBeverage(Beverage beverage) {
        beverages.add(beverage);
        return true;
    }

    @Override
    public Beverage deleteBeverage(long id) {
        Beverage beverage = getBeverageById(id);
        beverages.remove(beverage);
        return beverage;
    }

    @Override
    public Beverage getBeverageById(long id) {
        return beverages.stream()
                .filter(b -> b.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public long getBeverageCount() {
        return beverages.size();
    }
}