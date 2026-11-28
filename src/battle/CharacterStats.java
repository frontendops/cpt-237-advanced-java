package battle;
public class CharacterStats {
	
	private int speed;
	private int strength;
	private int defense;
	private int critical;
	

	public CharacterStats(int speed, int strength, int defense, int critical){
		this.speed = speed;
		this.strength = strength;
		this.defense = defense;
		this.critical = critical;
	}
	
	public int getSpeed() {
		return this.speed;
	}
	
	public int getStrength() {
		return this.strength;
	}
	
	public int getDefense() {
		return this.defense;
	}
	
	public int getCritical() {
		return this.critical;
	}
	
	public int getOverall() {
		return this.speed * this.strength * this.defense * this.critical;
	}
}