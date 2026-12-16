package p633;

import java.io.FileWriter;

public class Main {

	public static void main(String[] args) {
		String str = null;
		
		try {
			FileWriter fw = new FileWriter("data.txt");
			fw.write(str);
			fw.close();
		} catch (Exception e) {
			System.out.println("書き込みが失敗しました");
		}
		
		System.out.println("終わり");

	}

}
