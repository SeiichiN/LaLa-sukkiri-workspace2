package sample;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main2 {

	public static void main(String[] args) {
		System.out.print("日付を入力(yyyy/MM/dd) > ");
		String dateText = 
				new Scanner(System.in).nextLine();
		DateTimeFormatter fmt =
				DateTimeFormatter.ofPattern("yyyy/MM/dd");
		try {
			LocalDate ldate = 
					LocalDate.parse(dateText, fmt);
			System.out.println(ldate);
		} catch (DateTimeParseException e) {
			System.out.println("日付が不正です");
		}
		System.out.println("終わります");
	}

}
