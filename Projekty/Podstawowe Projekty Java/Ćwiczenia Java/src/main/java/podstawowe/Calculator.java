package podstawowe;

import java.util.Scanner;

public class Calculator {

	public static void main(String[] args) {
		double a;
		double b;
		System.out.println("Podaj liczby a i b:");
		System.out.print("a=");
		Scanner s = new Scanner(System.in);
		a = s.nextDouble();
		System.out.print("b=");
		b = s.nextDouble();
		System.out.println("a+b = " + (a + b));
		System.out.println("a-b = " + (a - b));
		System.out.println("a*b = " + (a * b));
		System.out.println("a/b = " + (a / b));
		System.out.println("a%b = " + (a % b));
		s.close();
	}

}
