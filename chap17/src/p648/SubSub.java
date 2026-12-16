package p648;

import java.io.FileWriter;
import java.io.IOException;

public class SubSub {
	public void fwrite(String str) throws IOException {
		FileWriter fw = new FileWriter("data.txt");
		fw.write(str);
		fw.close();
	}
}
