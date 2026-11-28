package boost;
import battle.CharacterStats;

public class SpeedBoost implements Boost {

	private int speedInc = 20;
	private int critInc = 10;
	
	public SpeedBoost() {}
	
	public CharacterStats updateStats(CharacterStats charStats) {
		final int speed = charStats.getSpeed();
		final int strength = charStats.getStrength();
		final int defense = charStats.getDefense();
		final int crit = charStats.getCritical();
		
		return new CharacterStats(speed + speedInc, strength, defense, crit + critInc);
	}
}