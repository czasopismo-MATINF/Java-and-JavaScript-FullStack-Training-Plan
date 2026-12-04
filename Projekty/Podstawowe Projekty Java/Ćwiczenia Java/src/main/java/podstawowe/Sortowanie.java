package podstawowe;
import java.util.Scanner;

public class Sortowanie {

	public static void main(String[] args) {
		System.out.println("Podaj 3 liczby:");
		Scanner s = new Scanner(System.in);
		System.out.print("a = ");
		double a = s.nextDouble();
		System.out.print("b = ");
		double b = s.nextDouble();
		System.out.print("c = ");
		double c = s.nextDouble();
		System.out.print("Liczby malejaco to: ");
		if(a > b) {
			if( a > c) {
				System.out.print(a);
				System.out.print(" ");
				if(b > c) {
					System.out.print(b);
					System.out.println(" " + c);
				} else {
					System.out.print(c);
					System.out.println(" " + b);
				}
			} else {
				System.out.print(c);
				System.out.print(" ");
				System.out.print(a);
				System.out.println(" " + b);
			}
		} else {
			if( b > c) {
				System.out.print(b);
				System.out.print(" ");
				if(a > c) {
					System.out.print(a);
					System.out.println(" " + c);
				} else {
					System.out.print(c);
					System.out.println(" " + a);
				}
			} else {
				System.out.print(c);
				System.out.print(" ");
				System.out.print(b);
				System.out.println(" " + a);
			}
		}
	}

}
