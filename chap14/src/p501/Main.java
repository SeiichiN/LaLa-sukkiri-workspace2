package p501;

import p499.Empty;

public class Main {

	public static void main(String[] args) {
		Object o1 = new Empty();
		Object o2 = new Hero();
		Object o3 = "こんにちは";

		String s = "さようなら";
		Hero h = new Hero();
		Printer p = new Printer();
		p.printAnything(s);
		p.printAnything(h);
		
	}
}
