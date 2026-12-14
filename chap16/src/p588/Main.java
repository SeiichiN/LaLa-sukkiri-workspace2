package p588;

import java.util.Iterator;
import java.util.LinkedList;

public class Main {

	public static void main(String[] args) {
		
		LinkedList<String> names = new LinkedList<>();
		names.add("湊");
		names.add("朝香");
		names.add("菅原");
		
		Iterator<String> it = names.iterator();
		while (it.hasNext() == true) {
			String s = it.next();
			System.out.println(s);
		}
	}

}
