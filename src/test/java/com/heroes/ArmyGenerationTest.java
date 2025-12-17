package com.heroes;

import com.heroes.algorithms.ArmyGenerator;
import com.heroes.models.*;
import org.junit.jupiter.api.Test;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class ArmyGeneratorTest {
    
    @Test
    void testGenerateArmyWithinBudget() {
        ArmyGenerator generator = new ArmyGenerator();
        
        Map<UnitType, Integer> limits = new HashMap<>();
        limits.put(new UnitType("Warrior", 10, 8, 5, 20), 10);
        limits.put(new UnitType("Archer", 7, 10, 3, 15), 8);
        limits.put(new UnitType("Knight", 15, 12, 8, 25), 5);
        
        Army army = generator.generate(limits, 100);
        
        assertNotNull(army);
        assertFalse(army.isEmpty());
        assertTrue(army.getTotalCost() <= 100);
    }
    
    @Test
    void testEmptyLimitsReturnsEmptyArmy() {
        ArmyGenerator generator = new ArmyGenerator();
        Army army = generator.generate(new HashMap<>(), 100);
        
        assertNotNull(army);
        assertTrue(army.isEmpty());
    }
    
    @Test
    void testZeroBudgetReturnsEmptyArmy() {
        ArmyGenerator generator = new ArmyGenerator();
        
        Map<UnitType, Integer> limits = new HashMap<>();
        limits.put(new UnitType("Warrior", 10, 8, 5, 20), 10);
        
        Army army = generator.generate(limits, 0);
        
        assertNotNull(army);
        assertTrue(army.isEmpty());
    }
}