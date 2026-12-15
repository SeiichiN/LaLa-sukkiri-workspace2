package sample;

public class Main4 {

	public static void main(String[] args) {
		System.out.println("3秒まて");
		try {
			Thread.sleep(3000L);
		} catch (InterruptedException e) {
			// TODO 自動生成された catch ブロック
			e.printStackTrace();
		}
		System.out.println("お待ち");

	}

}
