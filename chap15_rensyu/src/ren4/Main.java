package ren4;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class Main {

	public static void main(String[] args) {
		Date now = new Date();
		Calendar c = Calendar.getInstance();
		c.setTime(now);  // now -- long値
		int day = c.get(Calendar.DAY_OF_MONTH); // 14
		c.set(Calendar.DAY_OF_MONTH, day + 100);
		Date day100 = c.getTime();  // Wed Mar 24 14:28:32 JST 2027
		SimpleDateFormat sdf = 
				new SimpleDateFormat("西暦yyyy年MM月dd日");
		String s = sdf.format(day100);
		System.out.println(s); 
		// 西暦2027年03月24日
	}

}
