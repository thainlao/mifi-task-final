package com.heroes.algorithms;

import com.heroes.interfaces.IPathFinder;
import com.heroes.models.Position;
import java.util.*;

public class PathFinder implements IPathFinder {
    
    /**
     * Поиск кратчайшего пути с использованием алгоритма A*
     * Алгоритмическая сложность: O(n log n) где n - количество узлов сетки
     * В худшем случае: O(b^d) где b - коэффициент ветвления, d - глубина
     * Но с эвристикой и правильной реализацией близко к O(n log n)
     */
    @Override
    public List<Position> findPath(Position start, Position target, 
                                  Set<Position> obstacles, 
                                  int gridWidth, int gridHeight) {
        
        // Проверка входных данных
        if (start == null || target == null) {
            return Collections.emptyList();
        }
        
        if (!isValidPosition(start, gridWidth, gridHeight) || 
            !isValidPosition(target, gridWidth, gridHeight)) {
            return Collections.emptyList();
        }
        
        if (start.equals(target)) {
            return Collections.singletonList(start);
        }
        
        if (obstacles != null && obstacles.contains(target)) {
            return Collections.emptyList();
        }
        
        // Инициализация
        PriorityQueue<Node> openSet = new PriorityQueue<>(Comparator.comparingInt(n -> n.fCost));
        Map<Position, Node> allNodes = new HashMap<>();
        
        Node startNode = new Node(start, null, 0, heuristic(start, target));
        openSet.add(startNode);
        allNodes.put(start, startNode);
        
        System.out.println("Pathfinding from " + start + " to " + target);
        
        // Основной цикл A*
        while (!openSet.isEmpty()) {
            Node current = openSet.poll();
            current.closed = true;
            
            // Цель достигнута
            if (current.position.equals(target)) {
                System.out.println("Path found! Length: " + current.gCost);
                return reconstructPath(current);
            }
            
            // Исследование соседей
            for (Position neighborPos : getNeighbors(current.position, gridWidth, gridHeight)) {
                // Проверяем, не является ли сосед препятствием
                if (obstacles != null && obstacles.contains(neighborPos)) {
                    continue;
                }
                
                Node neighbor = allNodes.get(neighborPos);
                if (neighbor == null) {
                    neighbor = new Node(neighborPos);
                    allNodes.put(neighborPos, neighbor);
                }
                
                // Пропускаем уже обработанные узлы
                if (neighbor.closed) {
                    continue;
                }
                
                // Стоимость перемещения к соседу
                int tentativeGCost = current.gCost + 1; // Все ребра имеют вес 1
                
                // Если нашли лучший путь к соседу
                if (tentativeGCost < neighbor.gCost) {
                    neighbor.parent = current;
                    neighbor.gCost = tentativeGCost;
                    neighbor.hCost = heuristic(neighborPos, target);
                    neighbor.fCost = neighbor.gCost + neighbor.hCost;
                    
                    if (!openSet.contains(neighbor)) {
                        openSet.add(neighbor);
                    } else {
                        // Перестроение кучи после изменения приоритета
                        openSet.remove(neighbor);
                        openSet.add(neighbor);
                    }
                }
            }
        }
        
        // Путь не найден
        System.out.println("No path found from " + start + " to " + target);
        return Collections.emptyList();
    }
    
    /**
     * Эвристическая функция (манхэттенское расстояние)
     * Допустимая и монотонная эвристика для сетки 4-х направлений
     */
    private int heuristic(Position a, Position b) {
        return Math.abs(a.x - b.x) + Math.abs(a.y - b.y);
    }
    
    /**
     * Получение соседних позиций (4 направления)
     */
    private List<Position> getNeighbors(Position pos, int gridWidth, int gridHeight) {
        List<Position> neighbors = new ArrayList<>(4);
        
        // Вверх
        if (pos.y > 0) {
            neighbors.add(new Position(pos.x, pos.y - 1));
        }
        // Вниз
        if (pos.y < gridHeight - 1) {
            neighbors.add(new Position(pos.x, pos.y + 1));
        }
        // Влево
        if (pos.x > 0) {
            neighbors.add(new Position(pos.x - 1, pos.y));
        }
        // Вправо
        if (pos.x < gridWidth - 1) {
            neighbors.add(new Position(pos.x + 1, pos.y));
        }
        
        return neighbors;
    }
    
    /**
     * Восстановление пути от конечного узла к начальному
     */
    private List<Position> reconstructPath(Node endNode) {
        List<Position> path = new LinkedList<>();
        Node current = endNode;
        
        while (current != null) {
            path.add(0, current.position);
            current = current.parent;
        }
        
        return path;
    }
    
    /**
     * Проверка валидности позиции
     */
    private boolean isValidPosition(Position pos, int gridWidth, int gridHeight) {
        return pos.x >= 0 && pos.x < gridWidth && 
               pos.y >= 0 && pos.y < gridHeight;
    }
    
    /**
     * Класс узла для алгоритма A*
     */
    private static class Node {
        final Position position;
        Node parent;
        int gCost = Integer.MAX_VALUE; // Стоимость от старта
        int hCost = 0;                 // Эвристическая стоимость до цели
        int fCost = Integer.MAX_VALUE; // Общая стоимость (g + h)
        boolean closed = false;        // Флаг обработки узла
        
        Node(Position position) {
            this.position = position;
        }
        
        Node(Position position, Node parent, int gCost, int hCost) {
            this.position = position;
            this.parent = parent;
            this.gCost = gCost;
            this.hCost = hCost;
            this.fCost = gCost + hCost;
        }
        
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Node node = (Node) o;
            return position.equals(node.position);
        }
        
        @Override
        public int hashCode() {
            return position.hashCode();
        }
    }
}