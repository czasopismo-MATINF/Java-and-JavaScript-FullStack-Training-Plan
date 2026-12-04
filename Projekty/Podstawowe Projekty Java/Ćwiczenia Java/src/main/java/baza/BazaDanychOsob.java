package baza;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Scanner;

public class BazaDanychOsob {

	public static LinkedList<Osoba> osoby = new LinkedList<Osoba>();
	
	public static void insertSampleData() {
		Osoba o = new Osoba();
		o.setImie("Mikołaj");
		o.setNazwisko("SUPER");
		o.setNumerTelefonu("123123123");
		o.setAdres("SŁONECZNA 123");
		o.setDataUrodzenia(new Date(1,1,2000));
		o.setStanKonta(100.25);
		o.setIloscDzieci(2);
		osoby.add(o);
	}
	
	public static void printDB() {
		System.out.println("OSOBY W BAZIE:");
		for(int i = 0; i < osoby.size(); ++i) {
			System.out.println("OSOBA nr. " + i + ":");
			osoby.get(i).print();
			System.out.println("--------------------------------");
		}
	}
	
	public static void printMenu() {
		System.out.println("MENU:");
		System.out.println("1 - dodaj osobe");
		System.out.println("2 - usun osobe");
		System.out.println("3 - wypisz baze");
		System.out.println("4 - wyszukaj osobe");
		System.out.println("5 - wyjscie");
	}
	
	public static void main(String args[]) throws FileNotFoundException {
		
		//insertSampleData();
		wczytaj();
		printDB();
		
		while(true) {
			printMenu();
			Scanner in = new Scanner(System.in);
			int opcja = in.nextInt();
			in.nextLine();
			switch(opcja) {
				case 1 : {
					Osoba o = new Osoba();
					o.readFromConsole();
					osoby.add(o);
				} break;
				case 2 : {
					System.out.println("Podaj numer osoby:");
					int numer = in.nextInt();
					in.nextLine();
					osoby.remove(numer);
				}; break;
				case 3 : {
					printDB();
				} break;
				case 4 : {
					System.out.println("Podaj fragment nazwiska:");
					String frag = in.nextLine();
					System.out.println("Wyniki wyszukiwania:");
					for(int i = 0; i < osoby.size(); ++i) {
						if(osoby.get(i).getNazwisko().indexOf(frag) >= 0) {
							osoby.get(i).print();
							System.out.println("=================");
						}
					}
				} break;
				case 5 : {
					zapisz();
					System.exit(0);
				} break;
			}
		}
		
	}

	private static void wczytaj() throws FileNotFoundException {
	      File file = new File("baza.txt");
	      Scanner in = new Scanner(file).useLocale(Locale.US);
	      while(in.hasNextLine()) {
	    	  Osoba o = new Osoba();
	    	  o.readFromScanner(in);
	    	  osoby.add(o);
	      }
	      in.close();
	}

	private static void zapisz() throws FileNotFoundException {
	      PrintWriter zapis = new PrintWriter("baza.txt");
	      for(Osoba o : osoby) {
	    	  o.write(zapis);
	      }
	      zapis.close();
	}
	
}
