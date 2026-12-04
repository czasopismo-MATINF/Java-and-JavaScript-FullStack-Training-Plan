package baza;

import java.io.PrintWriter;

public class Date {

    static enum Month {
        STYCZEŃ, LUTY, MARZEC, KWIECIEŃ, MAJ, CZERWIEC, LIPIEC, SIERPIEŃ, WRZESIEŃ, PAŹDZIERNIK, LISTOPAD, GRUDZIEŃ
    }

    private int day;
    private int month;
    private int year;

    public Date(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    public Date(int month, int year) {
        this(1, month, year);
    }

    public Date(int year) {
        this(1, 1, year);
    }

    public boolean isValid() {
        //TODO:
        //sprawdzenie czy dzien jest wlasciwy dla miesiaca, czy dzien, miesiac i rok są wlasciwe, czy luty jest 28 czy 29 dniowy
        return false;
    }

    public Month getMonthEnum() {
        return Date.Month.values()[this.month];
    }

    boolean isLeapYear() {
   		//TODO:
        //sprawdzenie czy rok jest przestepny
        return false;
    }

    boolean compareTo(Date date) {
        //TODO:
        //ktora data jest wczesniejsza, porownanie roku, miesiaca, dnia
        return false;
    }

    int calculateTime(Date date) {
        //TODO:
        //oblicz czas do daty date w dniach
        return 0;
    }

    static public void main(String args[]) {
    }

    public String toString() {
        return "" + this.year + "/" + this.month + "/" + this.day;
    }

    public void write(PrintWriter w) {
        w.println(year);
        w.println(month);
        w.println(day);
    }

}
