package podstawowe;

import java.util.Scanner;

public class Maximum {

	public static void main(String[] args) {

		System.out.println("Podaj 3 liczby:");
		Scanner s = new Scanner(System.in);
		System.out.print("a = ");
		double a = s.nextDouble();
		System.out.print("b = ");
		double b = s.nextDouble();
		System.out.print("c = ");
		double c = s.nextDouble();
		System.out.print("Najwieksza liczba to = ");
		
		/*
		if(a >= b) {
			if( a >= c) {
				System.out.println(a);
			} else {
				System.out.println(c);
			}
		} else {
			if( b >= c) {
				System.out.println(b);
			} else {
				System.out.println(c);
			}
		}
		*/
		double max = (a>=b) ? ( (a>=c)?a:c ) : ( (b>=c)?b:c );
		System.out.println(max);
		
		s.close();
	}

}
