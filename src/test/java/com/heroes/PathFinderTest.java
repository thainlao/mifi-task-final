package com.heroes;

import com.heroes.algorithms.PathFinder;
import com.heroes.models.Position;
import org.junit.jupiter.api.Test;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class PathFinderTest {
    
    @Test
    void testFindPathNoObstacles() {
        PathFinder pathFinder = new PathFinder();
        
        Position start = new Position(0, 0);
        Position target = new Position(3, 3);
        Set<Position> obstacles = new HashSet<>();
        
        List<Position> path = pathFinder.findPath(start, target, obstacles, 5, 5);
        
        assertNotNull(path);
        assertFalse(path.isEmpty());
        assertEquals(start, path.get(0));
        assertEquals(target, path.get(path.size() - 1));
        assertEquals(7, path.size()); // Длина манхэттенского пути
    }
    
    @Test
    void testFindPathWithObstacles() {
        PathFinder pathFinder = new PathFinder();
        
        Position start = new Position(0, 0);
        Position target = new Position(2, 2);
        
        Set<Position> obstacles = new HashSet<>();
        obstacles.add(new Position(1, 1));
        obstacles.add(new Position(1, 0));
        
        List<Position> path = pathFinder.findPath(start, target, obstacles, 3, 3);
        
        assertNotNull(path);
        assertFalse(path.isEmpty());
        assertEquals(target, path.get(path.size() - 1));
    }
    
    @Test
    void testNoPathFound() {
        PathFinder pathFinder = new PathFinder();
        
        Position start = new Position(0, 0);
        Position target = new Position(2, 2);
        
        Set<Position> obstacles = new HashSet<>();
        // Блокируем все возможные пути
        obstacles.add(new Position(0, 1));
        obstacles.add(new Position(1, 0));
        obstacles.add(new Position(1, 1));
        obstacles.add(new Position(1, 2));
        obstacles.add(new Position(2, 1));
        
        List<Position> path = pathFinder.findPath(start, target, obstacles, 3, 3);
        
        assertNotNull(path);
        assertTrue(path.isEmpty());
    }
}