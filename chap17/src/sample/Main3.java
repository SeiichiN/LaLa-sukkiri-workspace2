package sample;

import java.util.Scanner;

public class Main3 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		boolean repeat = true;
		int num = 0;
		while (repeat) {
			System.out.print("数字を入力 > ");
			String numText = scan.nextLine();
			try {
				num = Integer.parseInt(numText);
				repeat = false;
			} catch (NumberFormatException e) {
				System.out.println("数字を入力してください");
			}
		}
		System.out.println(num);

	}

}
