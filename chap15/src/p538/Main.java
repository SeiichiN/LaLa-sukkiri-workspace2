package p538;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		System.out.print("入力 > ");
		String s = new Scanner(System.in).nextLine();
		Util util = new Util();
		boolean result = util.isValid(s);
		if (result) {
			System.out.println("正しい");
		} else {
			System.out.println("間違いです");
		}
	}
	
}
