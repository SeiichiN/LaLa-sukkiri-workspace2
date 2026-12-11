package p532;

public class Main {

	public static void main(String[] args) {
		long start = System.currentTimeMillis();
		// bySB();     // 3ミリ秒
		plus();  // 114ミリ秒
		long end = System.currentTimeMillis();
		System.out.print("処理にかかった時間は");
		System.out.println((end - start) + "ミリ秒");
	}
	
	public static void plus() {
		String s = "";
		for (int i = 0; i < 10000; i++) {
			s += "java";
		}
		// System.out.println(s);
	}
	
	public static void bySB() {
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < 10000; i++) {
			sb.append("Java");
		}
		String s = sb.toString();
		// System.out.println(s);
	}

}
