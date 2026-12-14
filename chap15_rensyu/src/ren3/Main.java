package ren3;

public class Main {

	public static void main(String[] args) {
		String s = "UABFZ";
		String pattern1 = ".+";
		String pattern2 = "A[0-9][0-9]?";
		String pattern3 = "U[A-Z]{3}";
		if (s.matches(pattern3)) {
			System.out.println("マッチしました");
		} else {
			System.out.println("マッチしません");
		}

	}

}
