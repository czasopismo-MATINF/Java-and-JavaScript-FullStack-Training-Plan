package obiektowe;

public class Osoba {

	private String imie;
	private String nazwisko;
	private String numerTelefonu;
	private Date dataUrodzenia;
	private int iloscDzieci;
	private String adres;
	private double stanKonta;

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
	
}
