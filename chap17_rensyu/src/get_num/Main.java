package get_num;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		int num = getNum();
		System.out.println("数字は" + num);
	}
	
	public static int getNum() {
		int num  = 0;
		while (true) {
			System.out.print("数字を入力 > ");
			try {
				num = new Scanner(System.in).nextInt();
				break;
			} catch (InputMismatchException e) {
				System.out.println("数字ではありません");
			}
		}
		return num;
	}

	public static int getNum2() {
		int num  = 0;
		while (true) {
			System.out.print("数字を入力 > ");
			String numTxt = 
					new Scanner(System.in).nextLine();
			try {
				num = Integer.parseInt(numTxt);
				break;
			} catch (NumberFormatException e) {
				System.out.println("数字ではありません");
			}
		}
		return num;
	}

}
