package sample;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		System.out.print("日付を入力(yyyy/MM/dd) > ");
		String dateText = 
				new Scanner(System.in).nextLine();
		SimpleDateFormat f =
				new SimpleDateFormat("yyyy/MM/dd");
		try {
			Date d = f.parse(dateText);
			System.out.println(d);
		} catch (ParseException e) {
			System.out.println("エラー " + e.getMessage());
			e.printStackTrace();
		}

	}

}
