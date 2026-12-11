package p546;

public class Person {
	private String name;
	private String job;
	private int gold;
	
	public Person(String name, String job, int gold) {
		this.name = name;
		this.job = job;
		this.gold = gold;
	}

	public String getName() {
		return name;
	}

	public String getJob() {
		return job;
	}

	public int getGold() {
		return gold;
	}
}
