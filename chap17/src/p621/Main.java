package p621;

import java.io.FileWriter;
import java.io.IOException;

public class Main {

	public static void main(String[] args) {
	    try {
	    	FileWriter fw = new FileWriter("data.txt");
	    	fw.write("hello!");
	    	fw.close();
	    	System.out.println("書きました");
	    } catch(IOException e) {
	    	System.out.println("エラーです。中断します。");
	    }
	    System.out.println("終わります");
	}

}
