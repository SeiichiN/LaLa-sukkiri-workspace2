package p635;

import java.io.FileWriter;
import java.io.IOException;

public class Main {

	public static void main(String[] args) {
		String str = "hello";
		
		FileWriter fw = null;
		try {
			fw = new FileWriter("data.txt");
			fw.write(str);
		} catch (IOException e) {
			System.out.println("書き込みが失敗しました");
		} finally {
			if (fw != null) {
				try {
					fw.close();
				} catch (IOException e) {
					;
				}
			}
		}
		
		System.out.println("終わり");

	}

}
