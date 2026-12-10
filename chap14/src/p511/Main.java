package p511;

public class Main {

	public static void main(String[] args) {
		Hero.setRandomMoney();
		System.out.println(Hero.money);

		Hero h1 = new Hero();
		Hero h2 = new Hero();
		Hero h3 = new Hero();
		h1.hp = 70;
		h2.hp = 100;
		h3.hp = 120;
		h1.setRandomMoney();
		System.out.println(h1.money);
		System.out.println(h2.money);
		System.out.println(h3.money);
	}

}
