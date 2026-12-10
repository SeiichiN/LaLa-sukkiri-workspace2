package p511;

public class Hero {
	String name;
	int hp;
	static int money;
	
	public static void setRandomMoney() {
		Hero.money = (int)(Math.random() * 1000);
		// System.out.println(this.name + "の所持金を初期化した");
	}
	
	@Override
	public String toString() {
		return "Hero [name=" + name + ", hp=" + hp + ", money=" + money + "]";
	}
}
