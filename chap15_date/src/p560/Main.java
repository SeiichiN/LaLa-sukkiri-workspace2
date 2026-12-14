package p560;

import java.time.LocalDate;
import java.time.Period;

public class Main {

	public static void main(String[] args) {
		LocalDate d1 = LocalDate.of(2023, 1, 1);
		LocalDate d2 = LocalDate.of(2023, 1, 4);
		
		Period p1 = Period.ofDays(3);
		System.out.println(p1); // P3D
		Period p2 = Period.between(d1, d2);
		System.out.println(p2); // P3D
		
		LocalDate d3 = d2.plus(p2);
		System.out.println(d3);  // 2023-01-07
		
		Period age = Period.between(
						LocalDate.of(1985, 4, 17), 
						LocalDate.now());
		System.out.println(age.getYears());  // P41Y7M27D
		
	}

}
