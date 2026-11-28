package attack;
import battle.PlayerAction;

public class ArcherAttack implements AttackInterface {
    public PlayerAction extraDamage() {
        return new PlayerAction(15, "attack", "Deals 15 critical damage");
    }
}
