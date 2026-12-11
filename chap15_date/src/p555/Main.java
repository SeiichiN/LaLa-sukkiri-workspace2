package p555;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Main {

	public static void main(String[] args) throws ParseException {
		
		SimpleDateFormat f = 
				new SimpleDateFormat
				  ("yyyy/MM/dd HH:mm:ss");
		Date d = f.parse("2023/09/18 05:53:20");
		System.out.println(d);
		// Mon Sep 18 05:53:20 JST 2023
		
		Date now = new Date();
		String s = f.format(now);
		System.out.println(s);
		// 2026/12/11 16:21:38
	}

}
