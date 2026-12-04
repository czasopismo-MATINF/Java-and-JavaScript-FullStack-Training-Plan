package dziedziczenie.osoby;

public class Profesor extends Magister {
	
	public Profesor(String imie, String nazwisko, String adres, String numerTelefonu, int pensja) {
		super(imie, nazwisko, adres, numerTelefonu, pensja);
	}
	
	protected boolean czyHabilitowany;
	protected String wyklad;
	
}
