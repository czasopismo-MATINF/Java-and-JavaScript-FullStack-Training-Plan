package baza;

import java.io.PrintWriter;
import java.util.Calendar;
import java.util.Scanner;

public class Osoba {

	private String imie;
	private String nazwisko;
	private String numerTelefonu;
	private Date dataUrodzenia;
	private int iloscDzieci;
	private String adres;
	private double stanKonta;
	
	public void print() {
		System.out.println("Imie i nazwisko: " + imie + " " + nazwisko);
		System.out.println("Nr. telefonu: " + this.numerTelefonu);
		System.out.println("Data urodzenia: " + this.dataUrodzenia.toString());
		System.out.println("Adres: " + this.adres);
		System.out.println("Stan konta: " + this.stanKonta);
		System.out.println("Ilosc dzieci: " + this.iloscDzieci);
	}
	
	public void write(PrintWriter w) {
		w.println(imie);
		w.println(nazwisko);
		w.println(numerTelefonu);
		this.dataUrodzenia.write(w);
		w.println(iloscDzieci);
		w.println(adres);
		w.println(stanKonta);
	}
	
	public void readFromConsole() {
		Scanner in = new Scanner(System.in);
		System.out.println("Podaj imie i nazwisko:");
		this.imie = in.nextLine();
		this.nazwisko = in.nextLine();
		System.out.println("Podaj numer telefonu:");
		this.numerTelefonu = in.nextLine();
		System.out.println("Podaj rok, miesiac i dzien urodzenia:");
		int rok = in.nextInt();
		int miesiac = in.nextInt();
		int dzien = in.nextInt();
		this.dataUrodzenia = new Date(dzien, miesiac, rok);
		in.nextLine();
		System.out.println("Podaj adres:");
		this.adres = in.nextLine();
		System.out.println("Podaj ilosc dzieci:");
		this.iloscDzieci = in.nextInt();
		System.out.println("Podaj stan konta:");
		this.stanKonta = in.nextDouble();
	}

	public int getWiekWLatach() {
		return 0;
	}
	
	static public void main(String args[]) {
	}

	public String getImie() {
		return imie;
	}

	public void setImie(String imie) {
		this.imie = imie;
	}

	public String getNazwisko() {
		return nazwisko;
	}

	public void setNazwisko(String nazwisko) {
		this.nazwisko = nazwisko;
	}

	public String getNumerTelefonu() {
		return numerTelefonu;
	}

	public void setNumerTelefonu(String numerTelefonu) {
		this.numerTelefonu = numerTelefonu;
	}

	public Date getDataUrodzenia() {
		return dataUrodzenia;
	}

	public void setDataUrodzenia(Date dataUrodzenia) {
		this.dataUrodzenia = dataUrodzenia;
	}

	public int getIloscDzieci() {
		return iloscDzieci;
	}

	public void setIloscDzieci(int iloscDzieci) {
		this.iloscDzieci = iloscDzieci;
	}

	public String getAdres() {
		return adres;
	}

	public void setAdres(String adres) {
		this.adres = adres;
	}

	public double getStanKonta() {
		return stanKonta;
	}

	public void setStanKonta(double stanKonta) {
		this.stanKonta = stanKonta;
	}

	public void readFromScanner(Scanner in) {
		this.imie = in.nextLine();
		this.nazwisko = in.nextLine();
		this.numerTelefonu = in.nextLine();
		int rok = in.nextInt();
		int miesiac = in.nextInt();
		int dzien = in.nextInt();
		this.dataUrodzenia = new Date(dzien, miesiac, rok);
		this.iloscDzieci = in.nextInt();
		in.nextLine();
		this.adres = in.nextLine();
		System.out.println(adres);
		this.stanKonta = in.nextDouble();
		in.nextLine();
	}
	
}
