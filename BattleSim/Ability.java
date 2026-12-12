
public class Ability {
	  private String name;
	  private String message;
	  private int damage;
	  private int statChange;
	  private int manaCost;
	public Ability(String name, String message, int damage, int statChange, int manaCost) {
		this.name = name;
		this.message = message;
		this.damage = damage;
		this.statChange = statChange;
		this.manaCost = manaCost;
	}
	public String getMessage() {
		return message;
	}
	public String getName() {
		return name;
	}
	public int getDamage() {
		return damage;
	}
	public int getStatChange() {
		return statChange;
	}
	public int getMana() {
		return manaCost;
	}
}
