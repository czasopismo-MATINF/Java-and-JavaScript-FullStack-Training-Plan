package podstawowe;
import java.util.Scanner;

public class Funkcja2 {

	public static void main(String[] args) {
		System.out.println("Obliczenia funkcji  (z*z-3*z+2)/(z*z*z+4*z*z-2*z*z-1)");
		double z = 11.3;
		Scanner s = new Scanner(System.in);
		System.out.print("Podaj z = ");
		z = s.nextDouble();
		double f = (z*z-3*z+2)/(z*z*z+4*z*z-2*z*z-1);
		System.out.println("f(z) = " + f);
	}

}
