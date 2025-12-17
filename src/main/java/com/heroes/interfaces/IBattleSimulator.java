package com.heroes.interfaces;

import com.heroes.models.Army;

public interface IBattleSimulator {
    /**
     * Симуляция боя между двумя армиями
     * @param army1 Первая армия
     * @param army2 Вторая армия
     * @return Результат боя
     */
    BattleResult simulate(Army army1, Army army2);
    
    class BattleResult {
        private final Army winner;
        private final int rounds;
        private final int remainingUnits;
        
        public BattleResult(Army winner, int rounds) {
            this.winner = winner;
            this.rounds = rounds;
            this.remainingUnits = winner.getAliveCount();
        }
        
        public Army getWinner() { return winner; }
        public int getRounds() { return rounds; }
        public int getRemainingUnits() { return remainingUnits; }
        
        @Override
        public String toString() {
            return winner.getName() + " wins in " + rounds + " rounds! " + 
                   remainingUnits + " units remaining.";
        }
    }
}