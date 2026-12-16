package p647;

import java.util.InputMismatchException;

public class Main {

	public static void main(String[] args) {
		Sub sub = new Sub();
		try {
			sub.printNum();
		} catch (InputMismatchException e) {
			System.out.println("数字じゃないね");
		}
	}

}
