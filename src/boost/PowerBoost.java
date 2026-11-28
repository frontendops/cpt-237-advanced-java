package boost;
import battle.CharacterStats;

public class PowerBoost implements Boost {

	private int strengthInc = 20;
	private int defenseInc = 10;
	
	public PowerBoost() {}
	
	
	public CharacterStats updateStats(CharacterStats charStats) {
		final int speed = charStats.getSpeed();
		final int strength = charStats.getStrength();
		final int defense = charStats.getDefense();
		final int crit = charStats.getCritical();
		
		return new CharacterStats(speed, strength + strengthInc, defense + defenseInc, crit);
	}
}