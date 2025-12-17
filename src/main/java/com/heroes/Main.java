package com.heroes;

import com.heroes.algorithms.*;
import com.heroes.models.*;
import java.util.*;

public class Main {
    
    public static void main(String[] args) {
        System.out.println("=== Heroes Algorithms Project ===\n");
        
        // 1. Тестирование генерации армии
        testArmyGeneration();
        
        // 2. Тестирование поиска пути
        testPathFinding();
        
        // 3. Тестирование симуляции боя
        testBattleSimulation();
        
        System.out.println("\n=== All tests completed ===");
    }
    
    private static void testArmyGeneration() {
        System.out.println("1. Testing Army Generation:");
        
        ArmyGenerator generator = new ArmyGenerator();
        
        // Создаем типы юнитов
        UnitType warrior = new UnitType("Warrior", 10, 8, 5, 20);
        UnitType archer = new UnitType("Archer", 7, 10, 3, 15);
        UnitType knight = new UnitType("Knight", 15, 12, 8, 25);
        UnitType mage = new UnitType("Mage", 12, 15, 2, 18);
        
        // Устанавливаем лимиты
        Map<UnitType, Integer> limits = new HashMap<>();
        limits.put(warrior, 10);
        limits.put(archer, 8);
        limits.put(knight, 5);
        limits.put(mage, 6);
        
        // Генерируем армию на 100 очков
        Army army = generator.generate(limits, 100);
        
        System.out.println("Generated army:");
        System.out.println("Total units: " + army.getUnits().size());
        System.out.println("Total cost: " + army.getTotalCost());
        
        // Группируем по типам
        Map<String, Integer> unitCounts = new HashMap<>();
        for (Unit unit : army.getUnits()) {
            String typeName = unit.getType().getName();
            unitCounts.put(typeName, unitCounts.getOrDefault(typeName, 0) + 1);
        }
        
        System.out.println("Composition:");
        unitCounts.forEach((type, count) -> 
            System.out.println("  " + type + ": " + count + " units")
        );
        
        System.out.println();
    }
    
    private static void testPathFinding() {
        System.out.println("2. Testing Path Finding:");
        
        PathFinder pathFinder = new PathFinder();
        
        // Тест 1: Простой путь без препятствий
        Position start = new Position(0, 0);
        Position target = new Position(4, 4);
        Set<Position> obstacles = new HashSet<>();
        
        System.out.println("Test 1: Simple path from " + start + " to " + target);
        List<Position> path1 = pathFinder.findPath(start, target, obstacles, 5, 5);
        System.out.println("Path found: " + (path1.isEmpty() ? "No" : "Yes"));
        if (!path1.isEmpty()) {
            System.out.println("Path length: " + path1.size());
            System.out.println("Path: " + path1);
        }
        
        // Тест 2: Путь с препятствиями
        System.out.println("\nTest 2: Path with obstacles");
        obstacles.add(new Position(1, 1));
        obstacles.add(new Position(2, 2));
        obstacles.add(new Position(3, 3));
        
        List<Position> path2 = pathFinder.findPath(start, target, obstacles, 5, 5);
        System.out.println("Path found: " + (path2.isEmpty() ? "No" : "Yes"));
        if (!path2.isEmpty()) {
            System.out.println("Path length: " + path2.size());
            System.out.println("Path: " + path2);
        }
        
        System.out.println();
    }
    
    private static void testBattleSimulation() {
        System.out.println("3. Testing Battle Simulation:");
        
        // Создаем алгоритмы
        TargetSelector selector = new TargetSelector();
        BattleSimulator simulator = new BattleSimulator(selector);
        
        // Создаем типы юнитов
        UnitType warrior = new UnitType("Warrior", 10, 10, 5, 30);
        UnitType archer = new UnitType("Archer", 8, 12, 3, 20);
        UnitType knight = new UnitType("Knight", 15, 15, 8, 40);
        
        // Создаем армию 1
        List<Unit> army1Units = new ArrayList<>();
        army1Units.add(new Unit(warrior, new Position(0, 0)));
        army1Units.add(new Unit(archer, new Position(1, 0)));
        army1Units.add(new Unit(knight, new Position(2, 0)));
        Army army1 = new Army(army1Units, "Red Army");
        
        // Создаем армию 2
        List<Unit> army2Units = new ArrayList<>();
        army2Units.add(new Unit(warrior, new Position(4, 4)));
        army2Units.add(new Unit(archer, new Position(3, 4)));
        army2Units.add(new Unit(knight, new Position(2, 4)));
        Army army2 = new Army(army2Units, "Blue Army");
        
        // Запускаем симуляцию
        System.out.println("Starting battle between " + army1 + " and " + army2);
        
        BattleSimulator.BattleResult result = simulator.simulate(army1, army2);
        
        System.out.println("\nBattle result:");
        System.out.println("Winner: " + result.getWinner().getName());
        System.out.println("Rounds: " + result.getRounds());
        System.out.println("Remaining units: " + result.getRemainingUnits());
    }
}