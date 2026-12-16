package ren3;

public class Main {

	public static void main(String[] args) {
		
		String numTxt = "３";
		try {
			int i = Integer.parseInt(numTxt);
			System.out.println(i);
		} catch(NumberFormatException e) {
			System.out.println("例外が発生しました");
		}

	}

}
