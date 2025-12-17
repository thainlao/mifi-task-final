package com.heroes.models;

public class UnitType {
    private final String name;
    private final int cost;
    private final int attack;
    private final int defense;
    private final int health;
    private final int range;
    private final int moveRange;
    
    public UnitType(String name, int cost, int attack, int defense, int health) {
        this(name, cost, attack, defense, health, 1, 1);
    }
    
    public UnitType(String name, int cost, int attack, int defense, 
                   int health, int range, int moveRange) {
        this.name = name;
        this.cost = cost;
        this.attack = attack;
        this.defense = defense;
        this.health = health;
        this.range = range;
        this.moveRange = moveRange;
    }
    
    public String getName() { return name; }
    public int getCost() { return cost; }
    public int getAttack() { return attack; }
    public int getDefense() { return defense; }
    public int getHealth() { return health; }
    public int getRange() { return range; }
    public int getMoveRange() { return moveRange; }
    
    // ДОБАВЬТЕ ЭТОТ МЕТОД
    public double getEfficiencyRatio() {
        if (cost == 0) return 0;
        return (double) attack / cost;
    }
    
    @Override
    public String toString() {
        return name + " [C:" + cost + " A:" + attack + " D:" + defense + " H:" + health + "]";
    }
}