package ren5;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Main {

	public static void main(String[] args) {
		LocalDate today = LocalDate.now();  // 2026-12-14
		LocalDate day100 = today.plusDays(100);  // 2027-03-24
		DateTimeFormatter dtf = 
				DateTimeFormatter.ofPattern("西暦yyyy年MM月dd日");
		String s = day100.format(dtf);
		System.out.println(s);  // 西暦2027年03月24日

	}

}
