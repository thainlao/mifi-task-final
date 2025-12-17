package com.heroes.algorithms;

import com.heroes.interfaces.IArmyGenerator;
import com.heroes.models.Army;
import com.heroes.models.Unit;
import com.heroes.models.UnitType;
import java.util.*;

public class ArmyGenerator implements IArmyGenerator {
    
    @Override
    public Army generate(Map<UnitType, Integer> unitLimits, int maxPoints) {
        if (unitLimits == null || unitLimits.isEmpty() || maxPoints <= 0) {
            return new Army("Empty Army");
        }
        
        // Создаем список типов юнитов с их лимитами
        List<UnitTypeInfo> unitInfos = new ArrayList<>();
        for (Map.Entry<UnitType, Integer> entry : unitLimits.entrySet()) {
            if (entry.getKey().getCost() > 0) {
                unitInfos.add(new UnitTypeInfo(
                    entry.getKey(), 
                    entry.getValue()
                ));
            }
        }
        
        // Сортируем по эффективности (атака/стоимость) в убывающем порядке
        unitInfos.sort((a, b) -> {
            double ratioA = a.unitType.getEfficiencyRatio();
            double ratioB = b.unitType.getEfficiencyRatio();
            return Double.compare(ratioB, ratioA); // Убывание
        });
        
        // Жадный алгоритм заполнения армии
        List<Unit> armyUnits = new ArrayList<>();
        int remainingPoints = maxPoints;
        
        for (UnitTypeInfo info : unitInfos) {
            if (remainingPoints <= 0) break;
            
            UnitType type = info.unitType;
            int maxAllowed = info.maxCount;
            int unitCost = type.getCost();
            
            // Сколько таких юнитов мы можем себе позволить
            int affordableUnits = Math.min(
                maxAllowed,
                remainingPoints / unitCost
            );
            
            // Добавляем юниты в армию
            for (int i = 0; i < affordableUnits; i++) {
                armyUnits.add(new Unit(type));
                remainingPoints -= unitCost;
                
                if (remainingPoints < unitCost) {
                    break;
                }
            }
        }
        
        // Оптимизация армии
        optimizeArmy(armyUnits, unitInfos, remainingPoints);
        
        System.out.println("Generated army with " + armyUnits.size() + 
                          " units, total cost: " + 
                          armyUnits.stream().mapToInt(Unit::getCost).sum());
        
        return new Army(armyUnits, "Generated Army");
    }
    
    private void optimizeArmy(List<Unit> armyUnits, 
                             List<UnitTypeInfo> unitInfos, 
                             int remainingPoints) {
        
        if (remainingPoints <= 0 || armyUnits.isEmpty()) return;
        
        Map<UnitType, Double> efficiencyMap = new HashMap<>();
        for (UnitTypeInfo info : unitInfos) {
            efficiencyMap.put(info.unitType, info.unitType.getEfficiencyRatio());
        }
        
        armyUnits.sort((a, b) -> {
            double effA = efficiencyMap.getOrDefault(a.getType(), 0.0);
            double effB = efficiencyMap.getOrDefault(b.getType(), 0.0);
            return Double.compare(effA, effB);
        });
        
        for (int i = 0; i < armyUnits.size(); i++) {
            Unit currentUnit = armyUnits.get(i);
            int currentCost = currentUnit.getCost();
            double currentEfficiency = efficiencyMap.getOrDefault(
                currentUnit.getType(), 0.0
            );
            
            for (UnitTypeInfo info : unitInfos) {
                UnitType betterType = info.unitType;
                int betterCost = betterType.getCost();
                double betterEfficiency = efficiencyMap.get(betterType);
                
                if (betterEfficiency > currentEfficiency && 
                    betterCost <= currentCost + remainingPoints) {
                    
                    Unit newUnit = new Unit(betterType);
                    remainingPoints -= (betterCost - currentCost);
                    armyUnits.set(i, newUnit);
                    
                    System.out.println("Optimization: Replaced " + 
                                      currentUnit.getType().getName() + 
                                      " with " + betterType.getName());
                    
                    break;
                }
            }
            
            if (remainingPoints <= 0) break;
        }
    }
    
    private static class UnitTypeInfo {
        final UnitType unitType;
        final int maxCount;
        
        UnitTypeInfo(UnitType unitType, int maxCount) {
            this.unitType = unitType;
            this.maxCount = maxCount;
        }
    }
}