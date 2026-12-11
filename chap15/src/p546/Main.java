package p546;

public class Main {

	public static void main(String[] args) {
		Person[] persons = new Person[3];
		persons[0] = new Person("minato", "hero", 280);
		persons[1] = new Person("asaka", "witch", 32000);
		persons[2] = new Person("sugawara", "sage", 41000);
		
		final String FORMAT = "%-9s %-13s 所持金%,6d";
		for (Person hero : persons) {
			String s = String.format
					(FORMAT, hero.getName(), hero.getJob(), hero.getGold());
			System.out.println(s);
		}

	}

}
