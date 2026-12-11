package p538;

public class Util {

	public boolean isValidPlayerName(String name) {
		return name.matches("[A-Z][A-Z0-9]{7}");
	}
	
	public boolean isValid(String str) {
		String pattern = "\\d{3}(-?\\d{4}){2}";
		return str.matches(pattern);
	}
}
