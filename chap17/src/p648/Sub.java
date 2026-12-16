package p648;

import java.io.IOException;

public class Sub {
	public void fwrite(String str) {
		SubSub subsub = new SubSub();
		try {
			subsub.fwrite(str);
		} catch (IOException e) {
			System.out.println("例外発生");
		}
	}
}
