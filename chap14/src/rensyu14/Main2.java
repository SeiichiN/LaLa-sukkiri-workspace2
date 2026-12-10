package rensyu14;

public class Main2 {

	public static void main(String[] args) {
		
		Account a1 = new Account();
		a1.accountNumber = "4649";
		a1.balance = 1000;
		Account a2 = new Account();
		a2.accountNumber = " 4649";
		a2.balance = 2000;
		
		if (a1.equals(a2)) {
			System.out.println("同じ口座");
		} else {
			System.out.println("違う口座");
		}
	}

}
