package com.heroes.interfaces;

import com.heroes.models.Unit;
import com.heroes.models.Army;
import java.util.List;

public interface ITargetSelector {
    /**
     * Выбор подходящих целей для атаки
     * @param attacker Атакующий юнит
     * @param targetArmy Армия противника
     * @return Список подходящих целей
     */
    List<Unit> getSuitableTargets(Unit attacker, Army targetArmy);
}