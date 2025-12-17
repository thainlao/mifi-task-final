package com.heroes.algorithms;

import com.heroes.interfaces.IBattleSimulator;
import com.heroes.interfaces.ITargetSelector;
import com.heroes.models.Army;
import com.heroes.models.Unit;
import java.util.*;

public class BattleSimulator implements IBattleSimulator {
    
    private final ITargetSelector targetSelector;
    
    public BattleSimulator(ITargetSelector targetSelector) {
        this.targetSelector = targetSelector;
    }
    
    @Override
    public BattleResult simulate(Army army1, Army army2) {
        if (army1 == null || army2 == null || army1.isEmpty() || army2.isEmpty()) {
            throw new IllegalArgumentException("Armies must not be null or empty");
        }
        
        System.out.println("Battle started: " + army1 + " vs " + army2);
        
        // Копируем списки живых юнитов
        List<Unit> allUnits = new ArrayList<>();
        allUnits.addAll(army1.getAliveUnits());
        allUnits.addAll(army2.getAliveUnits());
        
        int round = 1;
        final int MAX_ROUNDS = 1000;
        
        while (!army1.isEmpty() && !army2.isEmpty() && round <= MAX_ROUNDS) {
            System.out.println("\n--- Round " + round + " ---");
            
            // 1. Удаляем погибших юнитов перед сортировкой
            // Используем итератор для безопасного удаления
            Iterator<Unit> deadIterator = allUnits.iterator();
            while (deadIterator.hasNext()) {
                Unit unit = deadIterator.next();
                if (!unit.isAlive()) {
                    deadIterator.remove();
                    System.out.println(unit + " removed from battle");
                }
            }
            
            // Проверяем условия окончания боя после удаления погибших
            if (army1.isEmpty() || army2.isEmpty()) {
                break;
            }
            
            // 2. Сортируем оставшихся юнитов
            allUnits.sort((u1, u2) -> {
                int attackDiff = u2.getAttack() - u1.getAttack();
                if (attackDiff != 0) return attackDiff;
                return u2.getHealth() - u1.getHealth();
            });
            
            // 3. Создаем копию списка для безопасной итерации
            List<Unit> unitsToProcess = new ArrayList<>(allUnits);
            
            // 4. Каждый юнит совершает ход
            for (Unit attacker : unitsToProcess) {
                if (!attacker.isAlive()) continue;
                if (army1.isEmpty() || army2.isEmpty()) break;
                
                // Определяем армию противника
                Army enemyArmy = army1.contains(attacker) ? army2 : army1;
                Army friendlyArmy = army1.contains(attacker) ? army1 : army2;
                
                // Если противников нет, заканчиваем раунд
                if (enemyArmy.isEmpty()) break;
                
                // Выбираем цель для атаки
                List<Unit> targets = targetSelector.getSuitableTargets(attacker, enemyArmy);
                
                if (!targets.isEmpty()) {
                    // Выбираем первую подходящую цель
                    Unit target = targets.get(0);
                    performAttack(attacker, target);
                    
                    // Не удаляем цель сразу, отметим как погибшую
                    // Удаление произойдет в начале следующего раунда
                } else {
                    System.out.println(attacker + " has no valid targets");
                }
                
                // Проверяем условия окончания боя
                if (army1.isEmpty() || army2.isEmpty()) {
                    break;
                }
            }
            
            // Выводим статистику после раунда
            printRoundStatistics(round, army1, army2);
            
            round++;
        }
        
        // Определяем победителя
        Army winner = army1.isEmpty() ? army2 : army1;
        System.out.println("\n=== Battle finished in " + (round - 1) + " rounds ===");
        System.out.println("Winner: " + winner.getName());
        System.out.println("Remaining units: " + winner.getAliveCount());
        
        return new BattleResult(winner, round - 1);
    }
    
    /**
     * Выполнение атаки одного юнита по другому
     */
    private void performAttack(Unit attacker, Unit target) {
        int damage = calculateDamage(attacker, target);
        target.takeDamage(damage);
        
        System.out.println(attacker + " attacks " + target + 
                          " for " + damage + " damage");
        System.out.println(target + " health: " + target.getHealth());
    }
    
    /**
     * Расчет урона с учетом защиты
     */
    private int calculateDamage(Unit attacker, Unit target) {
        int baseDamage = attacker.getAttack();
        int targetDefense = target.getDefense();
        
        // Минимальный урон - 1, если атака > защиты
        if (baseDamage <= targetDefense) {
            return 1;
        }
        
        return Math.max(1, baseDamage - targetDefense);
    }
    
    /**
     * Вывод статистики после раунда
     */
    private void printRoundStatistics(int round, Army army1, Army army2) {
        System.out.println("After round " + round + ":");
        System.out.println(army1.getName() + ": " + army1.getAliveCount() + " units alive");
        System.out.println(army2.getName() + ": " + army2.getAliveCount() + " units alive");
        
        // Выводим здоровье оставшихся юнитов
        if (army1.getAliveCount() <= 3) {
            System.out.print("  " + army1.getName() + " units: ");
            army1.getAliveUnits().forEach(u -> 
                System.out.print(u.getType().getName() + "[" + u.getHealth() + "] "));
            System.out.println();
        }
        
        if (army2.getAliveCount() <= 3) {
            System.out.print("  " + army2.getName() + " units: ");
            army2.getAliveUnits().forEach(u -> 
                System.out.print(u.getType().getName() + "[" + u.getHealth() + "] "));
            System.out.println();
        }
    }
}