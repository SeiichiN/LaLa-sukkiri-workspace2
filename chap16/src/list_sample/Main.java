package list_sample;

public class Main {

	public static void main(String[] args) {
		Hero h = new Hero();
		Potion potion = new Potion();
		h.takeItem(potion);
		h.takeItem(new Ether());
		h.takeItem(new Antidote());
		h.takeItem(new Map());
		
		h.useItem();
		h.listItem();

	}

}
