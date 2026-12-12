import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Battle {
	private Scanner in = new Scanner(System.in);
	private ArrayList<Ability> abilities; 
	private ArrayList<Integer> yourstats = new ArrayList<Integer>();
	private ArrayList<Ability> opponentabilities;
	private ArrayList<Integer> opponentstats = new ArrayList<Integer>();
	private ArrayList<Item> inventory;
	private int turns = 1;
	private boolean checkSpeed;
	private boolean usedItem;
	private boolean attemptEscape;
  private boolean result;

	public Battle(String message, ArrayList<Ability> abilities, ArrayList<Ability> opponentabilities, ArrayList<Item> inventory) {
    fillArrays();
		System.out.println(message);
    this.abilities = abilities;
    this.opponentabilities = opponentabilities;
    this.inventory = inventory;
		battleMain();
	}
	private void fillArrays() {
		yourstats.add(100); //hp
		yourstats.add(100); //mana
		yourstats.add(20); //attack
		yourstats.add(20); //defense
		yourstats.add(30); //speed
		yourstats.add(100); //maxHP
		yourstats.add(100); //maxMP
		opponentstats.add(100); //hp
		opponentstats.add(10); //attack
		opponentstats.add(10); //defense
		opponentstats.add(40); //speed
		opponentstats.add(100); //maxHP
	}
	private void battleMain() {
		if (turns == 1) {
			System.out.println("A battle has started! What will you do?");
		} else {
			System.out.println("Turn " + turns + ". What will you do?");
		}
		System.out.println();
		System.out.println("HP: " + yourstats.get(0) + "/" + yourstats.get(5) + "  MP: " + yourstats.get(1) + "/" + yourstats.get(6));
		System.out.println();
		usedItem = false;
		attemptEscape = false;
		System.out.println("ATTACK              ITEM");
		System.out.println("CHECK               RUN");
		String choice = in.next();
		while (!choice.equalsIgnoreCase("ATTACK") && !choice.equalsIgnoreCase("ITEM") && !choice.equalsIgnoreCase("CHECK") && !choice.equalsIgnoreCase("RUN")) {
			System.out.println("Please choose a valid option.");
			choice = in.next();
		}
		if (choice.equalsIgnoreCase("ATTACK")) {
			attack();
		} else if (choice.equalsIgnoreCase("ITEM")) {
			item();
		} else if (choice.equalsIgnoreCase("CHECK")) {
			check();
		} else if (choice.equalsIgnoreCase("RUN")) {
			run();
		}
	}
	private void attack() {
		System.out.println("Available abilities:");
		for (int i = 0; i < abilities.size(); i++) {
			System.out.print((i + 1) + "." + abilities.get(i).getName() + "  ");
		}
		System.out.println();
		System.out.println("Back (press 0)");
		System.out.println();
		System.out.println("MP: " + yourstats.get(1));
		int abilityNum = -1;
		   do {
			    try {
			        abilityNum = in.nextInt();
			        if (abilityNum < 0 || abilityNum > abilities.size()) {
			          System.out.println("Please select an available ability.");
			        }
			        } catch (InputMismatchException e) {
			        System.out.println("Please input the number of an ability.");
			        in.nextLine();
			      }
			    } while (abilityNum < 0 || abilityNum > abilities.size());
		if (abilityNum == 0) {
			battleMain();
		} else {
			Ability selected = abilities.get(abilityNum - 1);
			if (selected.getMana() > yourstats.get(1)) {
				System.out.println("You don't have enough mana!");
				System.out.println();
				attack();
			}
			checkSpeed = checkSpeed();
			if (!checkSpeed) {
				opponentTurn();
			}
			System.out.println("You used " + abilities.get(abilityNum - 1).getName() + "!");
			if (abilityNum == 4) {
				System.out.println("Your speed increased by " + selected.getStatChange() + "!"); 
				yourstats.set(4, yourstats.get(4) + selected.getStatChange());
			} else {
				System.out.println("Opponent lost " + (selected.getDamage() + (yourstats.get(2)/3) - (opponentstats.get(2)/4)) + " health! Used " + selected.getMana() + " mana!");
				opponentstats.set(0, opponentstats.get(0) - (selected.getDamage() + (yourstats.get(2)/3) - (opponentstats.get(2)/4)));
			}
			yourstats.set(1, yourstats.get(1) - selected.getMana());
			if (opponentstats.get(0) <= 0) {
				youWin();
			} else if (checkSpeed) {
				System.out.println();
				opponentTurn();
			} else {
				turns++;
				System.out.println();
				battleMain();
			}
		}
	}
	private void opponentTurn() {
		int selected = (int)(Math.random() * 4);
		System.out.println("Opponent used " + opponentabilities.get(selected).getName() + "!");
		if (selected == 3) {
			System.out.println("Opponent's defense increased by " + opponentabilities.get(selected).getStatChange());
			opponentstats.set(2, opponentstats.get(2) + opponentabilities.get(selected).getStatChange());
		} else {
			System.out.println("You lost " + (opponentabilities.get(selected).getDamage() + (opponentstats.get(1)/3) - (yourstats.get(3)/4))  + " health!");
			yourstats.set(0, yourstats.get(0) - (opponentabilities.get(selected).getDamage() + (opponentstats.get(1)/3) - (yourstats.get(3)/4)));
		}
		if (yourstats.get(0) <= 0) {
			youLose();
		} else {
			System.out.println();
			if (checkSpeed || usedItem || attemptEscape) {
				turns++;
				battleMain();
			}
		}
	}
	private boolean checkSpeed() {
		if (yourstats.get(4) < opponentstats.get(3)) {
			return false;
		} else if (yourstats.get(4) == opponentstats.get(3)) {
			if (Math.random() < 0.5) {
				return false;
			}
		}
		return true;
	}
	private void item() {
		System.out.println("Items in Inventory:");
		for (int i = 0; i < inventory.size(); i++) {
			System.out.print((i + 1) + "." + inventory.get(i).getName() + "(" + inventory.get(i).getQuantity() + ")  ");
		}
		System.out.println();
		System.out.println("Back (press 0)");
		System.out.println();
		System.out.println("HP: " + yourstats.get(0) + "/" + yourstats.get(5) + "  MP: " + yourstats.get(1) + "/" + yourstats.get(6));
		int itemNum = -1;
		do {
		    try {
		        itemNum = in.nextInt();
		        if (itemNum < 0 || itemNum > inventory.size()) {
		          System.out.println("Please select an available item.");
		        }
		        } catch (InputMismatchException e) {
		        System.out.println("Please input the number of an item.");
		        in.nextLine();
		      }
		    } while (itemNum < 0 || itemNum > inventory.size());
		if (itemNum == 0) {
			battleMain();
		} else {
			Item selected = inventory.get(itemNum - 1);
			System.out.println(selected.getDescription());
			System.out.println("Use " + selected.getName() + "?");
			System.out.println("YES           NO");
			String confirm = in.next();
			while (!confirm.equalsIgnoreCase("yes") && !confirm.equalsIgnoreCase("no")) {
				System.out.println("Please confirm yes or no.");
			}
			if (confirm.equalsIgnoreCase("no")) {
				item();
			} else if (confirm.equalsIgnoreCase("yes")) {
				if (!selected.getBattleUse()) {
					System.out.println("This item cannot be used in battle!");
					System.out.println();
					item();
				} else if (yourstats.get(0) == yourstats.get(5) && selected.getHealthEffect() > 0) {
					System.out.println("You are already at max health!");
					item();
				} else if (yourstats.get(1) == yourstats.get(6) && selected.getManaEffect() > 0) {
					System.out.println("You are already at max mana!");
					item();
				} else if (selected.getHealthEffect() > 0 && yourstats.get(5) - yourstats.get(0) < selected.getHealthEffect()) {
					yourstats.set(0, yourstats.get(5));
					selected.changeQuantity(-1);
					usedItem = true;
					opponentTurn();
				} else if (selected.getManaEffect() > 0 && yourstats.get(6) - yourstats.get(1) < selected.getManaEffect()) {
					yourstats.set(1, yourstats.get(6));
					selected.changeQuantity(-1);
					usedItem = true;
					opponentTurn();
				} else {
					yourstats.set(0, yourstats.get(0) + selected.getHealthEffect());
					yourstats.set(1, yourstats.get(1) + selected.getManaEffect());
					selected.changeQuantity(-1);
					usedItem = true;
					if (selected.getQuantity() == 0) {
						inventory.remove(inventory.indexOf(selected));
					}
					opponentTurn();
				}
			}
		}

	}
	private void check() {
		System.out.println("Your stats: ");
		System.out.println("HP: " + yourstats.get(0) + "/" + yourstats.get(5) + "  MP: " + yourstats.get(1) + "/" + yourstats.get(6) 
		+ "  Attack: " + yourstats.get(2) + "  Defense: " + yourstats.get(3)  + "  Speed: " + yourstats.get(4));
		System.out.println("Opponent stats: ");
		System.out.println("HP: " + opponentstats.get(0) + "/" + opponentstats.get(4) + "  Attack: " + opponentstats.get(1) + "  Defense: " + opponentstats.get(2) + "  Speed: " + opponentstats.get(3));
		System.out.println();
		battleMain();
	}
	private void run() {
		if (yourstats.get(4) > opponentstats.get(3) || Math.random() < 0.3) {
			System.out.println("You managed to escape the battle.");
		} else {
			System.out.println("You tried to escape, but your opponent caught back up with you.");
			attemptEscape = true;
			opponentTurn();
		}
	}
	private void youWin() {
		System.out.println();
		System.out.println("You Win! Gained 600 wizard dollars.");
    result = true;
	}
	private void youLose() {
		System.out.println();
		System.out.println("You lost! Even with all your magic powers. How embarrassing.");
    result = false;
	}
  public boolean playerWon() {
    return result;
  }

}
