package attack;

import battle.PlayerAction;

public interface AttackInterface {
    default PlayerAction attack() {
        PlayerAction base = baseDamage();
        PlayerAction extra = extraDamage(); // consumer implements extra damage based on class

        return new PlayerAction(base.getAmount() + extra.getAmount(), base.getAction(),
                base.getDescription() + ", " + extra.getDescription());
    }

    PlayerAction extraDamage();// functional method & lambda override

    private PlayerAction baseDamage() { // private interface method
        return new PlayerAction(5, "attack", "Base damage 5");

    }
}
