import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
	private static ArrayList<Ability> abilities = new ArrayList<Ability>(); 
	private static ArrayList<Ability> opponentabilities = new ArrayList<Ability>();
	private static ArrayList<Item> inventory = new ArrayList<Item>();

	public static void main(String[] args) {
		fillArrays();
    Battle battle = new Battle("You are a wizard. Suddenly a dude who you can test your stuff on appears. How convenient.", abilities, opponentabilities, inventory);
    // battle.playerWon()
	}
	public static void fillArrays() {
		abilities.add(new Ability("Fireball", "You throw some fire at your opponent.", 15, 0, 10));
		abilities.add(new Ability("Ice Blast", "You launch some solid water at your opponent.", 30, 0, 25));
		abilities.add(new Ability("Black Hole", "You create a black hole that does some damage to your opponent.", 40, 0, 40));
		abilities.add(new Ability("Time Shenanigans", "You manipulate time in order to increase your speed.", 0, 10, 30));
		opponentabilities.add(new Ability("Normal Punch", "Your opponent sluggishly extends their fist towards your face and manage to make contact.", 10, 0, 0));
		opponentabilities.add(new Ability("Kick", "Your opponent strikes with his leg.", 15, 0, 0));
		opponentabilities.add(new Ability("Serious Punch", "Your opponent lashes out with their fist with proper technique.", 30, 0, 0));
		opponentabilities.add(new Ability("Defensive Stance", "Your opponent assumes a defensive position.", 0, 10, 0));
		inventory.add(new Item("Health Potion", "Restores 25 HP.", 2, 25, 0, true));
		inventory.add(new Item("Mana Potion", "Restores 50 MP.", 1, 0, 50, true));
		inventory.add(new Item("Stick", "It's a bit sticky.", 1, 0, 0, false));
	}

}
