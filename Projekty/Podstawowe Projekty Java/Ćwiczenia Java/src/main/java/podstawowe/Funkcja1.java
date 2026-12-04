package podstawowe;
import java.util.Scanner;

public class Funkcja1 {

	public static void main(String[] args) {
		System.out.println("Obliczenia funkcji  Math.exp(Math.abs(x+2) - Math.pow(z, 3)*3.34 + Math.log10(z*z))");
		double z;
		Scanner s = new Scanner(System.in);
		System.out.print("Podaj z = ");
		z = s.nextDouble();
		double f = Math.exp(Math.abs(z+2) - Math.pow(z, 3)*3.34 + Math.log10(z*z));
		System.out.println("f(z) = " + f);
	}

}
