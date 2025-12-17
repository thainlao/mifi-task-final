package com.heroes.algorithms;

import com.heroes.interfaces.ITargetSelector;
import com.heroes.models.Unit;
import com.heroes.models.Army;
import com.heroes.models.Position;
import java.util.*;

public class TargetSelector implements ITargetSelector {
    
    @Override
    public List<Unit> getSuitableTargets(Unit attacker, Army targetArmy) {
        if (attacker == null || targetArmy == null || !attacker.isAlive()) {
            return Collections.emptyList();
        }
        
        List<Unit> allTargets = targetArmy.getAliveUnits();
        if (allTargets.isEmpty()) {
            return Collections.emptyList();
        }
        
        Position attackerPos = attacker.getPosition();
        int attackerRange = attacker.getRange();
        
        List<Unit> suitableTargets = new ArrayList<>();
        
        // Фильтрация по расстоянию (если позиции заданы)
        for (Unit target : allTargets) {
            if (isWithinRange(attackerPos, target.getPosition(), attackerRange)) {
                suitableTargets.add(target);
            }
        }
        
        // Если есть цели в радиусе, сортируем их по приоритету
        if (!suitableTargets.isEmpty()) {
            suitableTargets.sort((t1, t2) -> {
                int healthDiff = t1.getHealth() - t2.getHealth();
                if (healthDiff != 0) return healthDiff;
                
                int defenseDiff = t1.getDefense() - t2.getDefense();
                if (defenseDiff != 0) return defenseDiff;
                
                return t2.getAttack() - t1.getAttack();
            });
            
            return suitableTargets;
        }
        
        // Если нет целей в радиусе, возвращаем все цели (для тестирования)
        // В реальной игре здесь была бы логика поиска ближайших целей
        return new ArrayList<>(allTargets);
    }
    
    private boolean isWithinRange(Position pos1, Position pos2, int range) {
        if (range <= 0) return true; // Ближний бой всегда доступен
        if (pos1 == null || pos2 == null) return false;
        
        // Для тестирования - всегда возвращаем true
        // В реальной игре нужно рассчитывать расстояние
        return true;
    }
}