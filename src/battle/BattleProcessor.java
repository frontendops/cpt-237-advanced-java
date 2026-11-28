package battle;

public class BattleProcessor {
    private int playerHp;
    private int enemyHp = 100;
    private final int playerOriginalHp;
    private final int enemyOriginalHp = 100;

    public BattleProcessor(int playerHealth) {
        this.playerHp = playerHealth;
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

    public int getPlayerHp() {
        return this.playerHp;
    }

    public int getEnemyHp() {
        return this.enemyHp;
    }
    
    public int getEnemyOriginalHp() {
        return this.enemyOriginalHp;
    }
    
    public int getPlayerOriginalHp() {
        return this.playerOriginalHp;
    }
}
