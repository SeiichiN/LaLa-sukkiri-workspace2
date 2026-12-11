package p553;

import java.util.Calendar;
import java.util.Date;

public class Main {

	public static void main(String[] args) {
		Calendar c = Calendar.getInstance();
		c.set(2023, 8, 18, 5, 53, 20);
		// Mon Sep 18 05:53:20 JST 2023
		c.set(Calendar.MONTH, 9);
		// Wed Oct 18 05:53:20 JST 2023
		
		Date now = new Date();
		c.setTime(now);
		// Fri Dec 11 15:58:19 JST 2026
		Date d = c.getTime();
		System.out.println(d);
		
		int y = c.get(Calendar.YEAR);
		System.out.println("今年は" + y + "年です");
		// 今年は2026年です

	}

}
