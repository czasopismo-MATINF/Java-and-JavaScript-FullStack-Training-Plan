package podstawowe;

import java.util.Scanner;

public class DniTygodnia {

	public static void main(String args[]) {

		int year;
		int month;
		int day;

		Scanner s = new Scanner(System.in);
		System.out.print("Podaj rok = ");
		year = s.nextInt();
		System.out.print("Podaj miesiac = ");
		month = s.nextInt();
		System.out.print("Podaj dzien = ");
		day = s.nextInt();

		int distance = 0;
		if (year >= 2000) {
			
			/*
			 * tu zliczamy ilosc lat liczac kazdy rok po 365 dni
			 */
			distance += (year - 2000) * 365;
			/*
			 * tu dodajemy poprawke na lata przestepne
			 */
			if(year > 2000) {
				distance += (year - 2000 - 1)/4 + 1;
			}
			/*
			 * Jesli rok jest przzestepny to w switchu mamy 29 dni Jesli nie to 28
			 */
			if (year % 4 == 0 && (year % 100 != 0 || year % 400 == 0)) {
				switch (month) {
				case 12:
					distance += 30;
				case 11:
					distance += 31;
				case 10:
					distance += 30;
				case 9:
					distance += 31;
				case 8:
					distance += 31;
				case 7:
					distance += 30;
				case 6:
					distance += 31;
				case 5:
					distance += 30;
				case 4:
					distance += 31;
				case 3:
					distance += 29;
				case 2:
					distance += 31;
				case 1:
					distance += 0;
				}
			} else {
				switch (month) {
				case 12:
					distance += 30;
				case 11:
					distance += 31;
				case 10:
					distance += 30;
				case 9:
					distance += 31;
				case 8:
					distance += 31;
				case 7:
					distance += 30;
				case 6:
					distance += 31;
				case 5:
					distance += 30;
				case 4:
					distance += 31;
				case 3:
					distance += 28;
				case 2:
					distance += 31;
				case 1:
					distance += 0;
				}
			}
			/*
			 * odejmujemy jeden dzien - 1.1.2000
			 */
			distance += day - 1;
		}

		System.out.println("Distance : " + distance);

		/*
		 * dni numerujemy od zera i 1.1.2000 to jest sobota, czyli numer 5
		 */
		int start = 5;
		int end = (start + distance) % 7;
		switch (end) {
			case 0:
				System.out.println("Poniedzialek");
				break;
			case 1:
				System.out.println("Wtorek");
				break;
			case 2:
				System.out.println("Sroda");
				break;
			case 3:
				System.out.println("Czwartek");
				break;
			case 4:
				System.out.println("Piatek");
				break;
			case 5:
				System.out.println("Sobota");
				break;
			case 6:
				System.out.println("Niedziela");
				break;
		}

		s.close();
	}
}
