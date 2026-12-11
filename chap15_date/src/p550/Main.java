package p550;

import java.util.Date;

public class Main {

	public static void main(String[] args) {
		
		Date now = new Date();
		System.out.println(now);
		// Fri Dec 11 15:20:50 JST 2026
		
		System.out.println(now.getTime());
		// 1796970149680 -- エポックからの経過ミリ秒
		
		Date past = new Date(1694984000000L);
		System.out.println(past);
		// Mon Sep 18 05:53:20 JST 2023
	}

}
