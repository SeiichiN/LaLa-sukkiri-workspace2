package list_sample;

import java.util.ArrayList;
import java.util.List;

public class Test {

	public static void main(String[] args) {
		List<Item> inventory = new ArrayList<>();
		Potion potion = new Potion();
		inventory.add(potion);
		Ether ether = new Ether();
		inventory.add(ether);
		inventory.add(new Antidote());
		inventory.add(new Map());
		
		for (int i = 0; i < inventory.size(); i++) {
			System.out.print("(" + i + ")" + inventory.get(i).name + " ");
		}
		System.out.println();

	}

}
