package ren2;

public class Main {

	public static void main(String[] args) {
		String folder = "c:\\javadev";
		// String folder = "c:\\user\\";
		String file = "readme.txt";
		String s = makeFilePath(folder, file);
		System.out.println(s);
	}
	
	public static String makeFilePath(String folder,
			                           String file) {
		if (! folder.endsWith("\\")) {
			folder += "\\";
		}
		return folder + file;
	}

}
