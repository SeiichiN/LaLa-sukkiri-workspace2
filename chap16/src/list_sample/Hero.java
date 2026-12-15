package list_sample;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Hero {
	List<Item> inventory = new ArrayList<>();
	
	public void takeItem(Item item) {
		this.inventory.add(item);
	}
	
	public void listItem() {
		System.out.print("持ち物:");
		for (Item item : this.inventory) {
			System.out.print(item.name + " ");
		}
	}
	
	public void useItem() {
		System.out.println("どのアイテムを使いますか？");
		for (int i = 0; i < inventory.size(); i++) {
			System.out.print("(" + i + ")" + inventory.get(i).name + " ");
		}
		System.out.print(" > ");
		int num = new Scanner(System.in).nextInt();
		System.out.println("勇者は" + inventory.get(num).name + "を使った");
		this.inventory.remove(num);
	}
}
