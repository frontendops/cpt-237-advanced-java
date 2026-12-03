package battle;

import java.util.concurrent.atomic.AtomicBoolean;

public class BattleProcessor {
    private int playerHp;
    private int playerStrength;
    private int enemyHp = 100;
    private final int playerOriginalHp;
    private final int enemyOriginalHp = 100;
    private AtomicBoolean enemyTurn = new AtomicBoolean(false);

    public BattleProcessor(int playerHealth, int playerStrength) {
        this.playerHp = playerHealth;
        this.playerStrength = playerStrength;
        this.playerOriginalHp = playerHealth;
    }

    // either attack the enemy or heal the player
    public void applyAction(PlayerAction action) {
        if (action.getAction() == "attack") {
            this.enemyHp = this.enemyHp - action.getAmount();

        }

        if (action.getAction() == "heal") {
            this.playerHp = this.playerHp + action.getAmount();
        }

    }

    // either attack the enemy or heal the player
    public void applyEnemyAction(PlayerAction action) {
        if (action.getAction() == "attack") {
            this.playerHp = this.playerHp - action.getAmount();

        }

        if (action.getAction() == "heal") {
            this.enemyHp = this.enemyHp + action.getAmount();
        }

    }

    public int getPlayerHp() {
        return this.playerHp;
    }

    public int getEnemyHp() {
        return this.enemyHp;
    }

    public double getPlayerStrength() {
        // get player strenght in percentage (60 = .60)
        return this.playerStrength * .01;
    }

    public int getEnemyOriginalHp() {
        return this.enemyOriginalHp;
    }

    public int getPlayerOriginalHp() {
        return this.playerOriginalHp;
    }

    // sets atomic boolean safely to true
    public void setEnemyTurnInProgress() {
        this.enemyTurn.compareAndExchange(false, true);
    }

    // sets atomic boolean safely to true
    public void setEnemyTurnCompleted() {
        this.enemyTurn.compareAndExchange(true, false);
    }

    public AtomicBoolean getEnemyTurnState() {
        return this.enemyTurn;
    }
}
