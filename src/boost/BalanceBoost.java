package boost;
import battle.CharacterStats;

public class BalanceBoost implements Boost {

	private int speedInc = 10;
	private int strengthInc = 10;
	private int defenseInc = 10;
	private int critInc = 10;
	
	
	public BalanceBoost() {}
	
	public CharacterStats updateStats(CharacterStats charStats) {
		final int speed = charStats.getSpeed();
		final int strength = charStats.getStrength();
		final int defense = charStats.getDefense();
		final int crit = charStats.getCritical();
		
		return new CharacterStats(speed + speedInc, strength + strengthInc, defense + defenseInc, crit + critInc);
	}
}