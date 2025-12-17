package com.heroes.models;

public class Unit {
    private final UnitType type;
    private int health;
    private Position position;
    private boolean isAlive;
    
    public Unit(UnitType type) {
        this.type = type;
        this.health = type.getHealth();
        this.position = new Position(0, 0);
        this.isAlive = true;
    }
    
    public Unit(UnitType type, Position position) {
        this(type);
        this.position = position;
    }
    
    public UnitType getType() { return type; }
    public int getHealth() { return health; }
    public void setHealth(int health) { 
        this.health = health; 
        this.isAlive = health > 0;
    }
    public Position getPosition() { return position; }
    public void setPosition(Position position) { this.position = position; }
    public boolean isAlive() { return isAlive; }
    
    public int getCost() { return type.getCost(); }
    public int getAttack() { return type.getAttack(); }
    public int getDefense() { return type.getDefense(); }
    public int getRange() { return type.getRange(); }
    public int getMoveRange() { return type.getMoveRange(); }
    
    public void takeDamage(int damage) {
        this.health = Math.max(0, health - damage);
        this.isAlive = health > 0;
    }
    
    public double getEfficiencyRatio() {
        return (double) type.getAttack() / type.getCost();
    }
    
    @Override
    public String toString() {
        return type.getName() + " [HP:" + health + " Pos:" + position + "]";
    }
}