package dziedziczenie.osoby;

import java.util.Date;

public class Pracownik extends Osoba {

	public Pracownik(String imie, String nazwisko, String adres, String numerTelefonu) {
		super(imie, nazwisko, adres, numerTelefonu);
	}

	protected String rodzajUmowy;
	protected Date dataWyplaty;
	protected int pensja;
	
	public void wyplacPensje(int pensja) {
		super.wyplac((int) (pensja * 1.2));
	}
	public void wplacPensje(int pensja) { super.wplac((int) (pensja * 0.8)); }
	
}
