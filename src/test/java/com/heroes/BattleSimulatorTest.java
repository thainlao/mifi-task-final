package com.heroes;

import com.heroes.algorithms.BattleSimulator;
import com.heroes.algorithms.TargetSelector;
import com.heroes.models.*;
import org.junit.jupiter.api.Test;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class BattleSimulatorTest {
    
    @Test
    void testBattleSimulation() {
        TargetSelector selector = new TargetSelector();
        BattleSimulator simulator = new BattleSimulator(selector);
        
        // Создаем армии
        UnitType warriorType = new UnitType("Warrior", 10, 10, 5, 30);
        UnitType archerType = new UnitType("Archer", 8, 12, 3, 20);
        
        List<Unit> army1Units = new ArrayList<>();
        army1Units.add(new Unit(warriorType));
        army1Units.add(new Unit(archerType));
        
        List<Unit> army2Units = new ArrayList<>();
        army2Units.add(new Unit(warriorType));
        army2Units.add(new Unit(archerType));
        
        Army army1 = new Army(army1Units, "Army 1");
        Army army2 = new Army(army2Units, "Army 2");
        
        // Запускаем симуляцию
        try {
            BattleSimulator.BattleResult result = simulator.simulate(army1, army2);
            
            assertNotNull(result);
            assertNotNull(result.getWinner());
            assertTrue(result.getRounds() > 0);
            assertTrue(result.getRemainingUnits() >= 0);
        } catch (Exception e) {
            fail("Battle simulation failed: " + e.getMessage());
        }
    }
}