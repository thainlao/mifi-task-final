package com.heroes.models;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Army {
    private final List<Unit> units;
    private final String name;
    
    public Army(List<Unit> units) {
        this(units, "Army");
    }
    
    public Army(List<Unit> units, String name) {
        this.units = new ArrayList<>(units);
        this.name = name;
    }
    
    public Army(String name) {
        this.units = new ArrayList<>();
        this.name = name;
    }
    
    public List<Unit> getUnits() { 
        return new ArrayList<>(units); 
    }
    
    public List<Unit> getAliveUnits() {
        return units.stream()
            .filter(Unit::isAlive)
            .collect(Collectors.toList());
    }
    
    public String getName() { return name; }
    
    public void addUnit(Unit unit) {
        units.add(unit);
    }
    
    public boolean removeUnit(Unit unit) {
        return units.remove(unit);
    }
    
    public boolean isEmpty() {
        // Проверяем, есть ли живые юниты
        return getAliveUnits().isEmpty();
    }
    
    public boolean contains(Unit unit) {
        return units.contains(unit);
    }
    
    public int getTotalCost() {
        return units.stream()
            .mapToInt(Unit::getCost)
            .sum();
    }
    
    public int getAliveCount() {
        return (int) units.stream()
            .filter(Unit::isAlive)
            .count();
    }
    
    @Override
    public String toString() {
        int alive = getAliveCount();
        return name + " [" + alive + "/" + units.size() + " units]";
    }
}