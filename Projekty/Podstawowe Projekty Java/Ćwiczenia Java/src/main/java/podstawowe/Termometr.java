package podstawowe;

import java.util.Scanner;

public class Termometr {

	public static void main(String[] args) {

		System.out.println("Podaj temperature w stopniach Celsjusza : ");
		System.out.print("TC = ");
		Scanner a = new Scanner(System.in);
		double TC = a.nextDouble();
		double TF = TC * 1.8 + 32;
		System.out.println("W Fahrenheitach wynosi = " + TF);

		System.out.println("Podaj temperature w stopniach Fahrenheita : ");
		System.out.print("TF = ");
		TF = a.nextDouble();
		TC = (TF - 32) / 1.8;
		System.out.println("W Celsjuszach wynosi = " + TC);

		a.close();
	}

}
