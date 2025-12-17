package com.heroes.interfaces;

import com.heroes.models.Army;
import com.heroes.models.UnitType;
import java.util.Map;

public interface IArmyGenerator {
    /**
     * Генерация армии в рамках заданных ограничений
     * @param unitLimits Ограничения по типам юнитов
     * @param maxPoints Максимальное количество очков
     * @return Сгенерированная армия
     */
    Army generate(Map<UnitType, Integer> unitLimits, int maxPoints);
}