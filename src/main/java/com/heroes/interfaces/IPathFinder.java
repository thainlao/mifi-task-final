package com.heroes.interfaces;

import com.heroes.models.Position;
import java.util.List;
import java.util.Set;

public interface IPathFinder {
    /**
     * Поиск кратчайшего пути на сетке
     * @param start Начальная позиция
     * @param target Целевая позиция
     * @param obstacles Множество препятствий
     * @param gridWidth Ширина сетки
     * @param gridHeight Высота сетки
     * @return Список позиций пути или пустой список если путь не найден
     */
    List<Position> findPath(Position start, Position target, 
                           Set<Position> obstacles, 
                           int gridWidth, int gridHeight);
}