package concurrent;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Consumer;

import battle.BattleProcessor;
import battle.PlayerAction;

public class EnemyTurn {
    // concurrent map of enemy moves
    private ConcurrentMap<Integer, PlayerAction> enemyMoveSet = new ConcurrentHashMap<>();
    {
        enemyMoveSet.put(1, new PlayerAction(10, "heal", "Enemy heals for 10hp."));
        enemyMoveSet.put(2, new PlayerAction(5, "attack", "Enemy attacks for 5hp."));
        enemyMoveSet.put(3, new PlayerAction(10, "attack", "Enemy attacks for 10hp."));
        enemyMoveSet.put(4, new PlayerAction(15, "attack", "Enemy attacks for 15hp. Critical Hit!"));
    }

    public synchronized void startEnemyTurn(BattleProcessor processor, Consumer<PlayerAction> resultsCallback) {
        System.out.println("Starting enemy attack");
        // chose a random one of the 4 attacks (keys 1-4)

        // Randomly select a number from 1-4
        int randomKey = (int) (Math.random() * 4) + 1;

        processor.applyEnemyAction(enemyMoveSet.get(randomKey));
        resultsCallback.accept(enemyMoveSet.get(randomKey));
    }
}
