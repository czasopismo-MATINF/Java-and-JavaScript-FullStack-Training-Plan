package podstawowe;
import java.util.Scanner;

public class Figury {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.print("Podaj promien kola r = ");
		double r = s.nextDouble();
		System.out.println("Pole = " + (Math.PI * r * r));
		System.out.println("Obwod = " + 2 * Math.PI * r);
		System.out.print("Podaj bok kwadratu a = ");
		double a = s.nextDouble();
		System.out.println("Pole = " + a*a);
		System.out.println("Obwod = " + 4 * a);
		System.out.println("Podaj dane trojkata:");
		System.out.print("Podaj podstawe a = ");
		a = s.nextDouble();
		System.out.print("Podaj wysokosc h = ");
		double h = s.nextDouble();
		System.out.println("Pole = " + 0.5*a*h);
		System.out.println("Podaj boki prostokata:");
		System.out.print("a = ");
		a = s.nextDouble();
		System.out.print("b = ");
		double b = s.nextDouble();
		System.out.println("Pole = " + a * b);
		System.out.println("Obwod = " + (2*a + 2*b));
	}

}
