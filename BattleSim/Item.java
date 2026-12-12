
public class Item {
	private String name;
	private String description;
	private int quantity;
	private int healthEffect;
	private int manaEffect;
	private boolean battleUse;
	public Item(String name, String description, int quantity, int healthEffect, int manaEffect, boolean battleUse) {
		this.name = name;
		this.description = description;
		this.quantity = quantity;
		this.healthEffect = healthEffect;
		this.manaEffect = manaEffect;
		this.battleUse = battleUse;
	}
	public String getName() {
		return name;
	}
	public String getDescription() {
		return description;
	}
	public int getQuantity() {
		return quantity;
	}
	public int getHealthEffect() {
		return healthEffect;
	}
	public int getManaEffect() {
		return manaEffect;
	}
	public boolean getBattleUse() {
		return battleUse;
	}
	public void changeQuantity(int n) {
		quantity += n;
	}
}
