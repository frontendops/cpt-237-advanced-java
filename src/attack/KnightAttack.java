package attack;
import battle.PlayerAction;

public class KnightAttack implements AttackInterface {
    public PlayerAction extraDamage() {
        return new PlayerAction(10, "attack", "Deals 10 close range damage");
    }
}
