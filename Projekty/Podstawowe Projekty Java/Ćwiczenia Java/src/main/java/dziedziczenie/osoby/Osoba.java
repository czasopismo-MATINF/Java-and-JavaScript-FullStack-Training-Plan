package dziedziczenie.osoby;

public class Osoba {

	protected String imie;
	protected String nazwisko;
	protected String adres;
	protected String numerTelefonu;
	protected int stanKonta = 0;
	
	public Osoba(String imie, String nazwisko, String adres, String numerTelefonu) {
		super();
		this.imie = imie;
		this.nazwisko = nazwisko;
		this.adres = adres;
		this.numerTelefonu = numerTelefonu;
	}
	
	public void wplac(int kwota) { this.stanKonta += kwota; }
	public void wyplac(int kwota) { this.stanKonta -= kwota; }
	public void print() {}
	
}
