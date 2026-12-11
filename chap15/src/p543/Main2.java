package p543;

public class Main2 {

	public static void main(String[] args) {
		String str = "こんにちはJava";
		char[] data1 = str.toCharArray();
		for (char c : data1) {
			// System.out.println(c);
		}
		byte[] data2 = str.getBytes();
		for (byte b : data2) {
			System.out.println(b);
		}
	}

}
