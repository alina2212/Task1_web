package com.ehu.javacafe.service;

import com.ehu.javacafe.entity.Beverage;
import com.ehu.javacafe.repository.BeverageRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;

public class BeverageSelectorTest {

    private BeverageRepository beverageRepository;
    private BeverageSelectorRandom beverageSelector;

    @BeforeEach
    void setUp() {
        beverageRepository = Mockito.mock(BeverageRepository.class);
        beverageSelector = new BeverageSelectorRandom(beverageRepository);
    }

    @Test
    void testSelectBeverage() {

        when(beverageRepository.getBeverageCount()).thenReturn(5L);
        Beverage mockBeverage = new Beverage();
        mockBeverage.setId(1L);
        mockBeverage.setName("Test Coffee");
        when(beverageRepository.getBeverageById(anyLong())).thenReturn(mockBeverage);

        List<Beverage> result = beverageSelector.selectBeverage();


        Assertions.assertNotNull(result);
        Assertions.assertFalse(result.isEmpty());

        Assertions.assertTrue(result.size() >= 1 && result.size() <= 3);
        Assertions.assertEquals("Test Coffee", result.get(0).getName());
    }
}
