package boost;
import battle.CharacterStats;

public class BoostGeneric<T extends Boost> {
	T content;
	
	public BoostGeneric(T content) {
		this.content = content;
	}
	
	public CharacterStats updateStats(CharacterStats charStats) {
		return content.updateStats(charStats);
	}
}