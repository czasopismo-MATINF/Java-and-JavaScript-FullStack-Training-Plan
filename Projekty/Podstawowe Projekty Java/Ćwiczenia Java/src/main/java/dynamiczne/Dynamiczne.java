import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Dynamiczne {

	static public void obliczReszte(List<Integer> monety, int kwota) throws Exception {
		if(kwota <= 0) {
			throw new Exception("Kwota mniejsza od zera.");
		}
		int kwoty[] = new int[kwota+1];
		int rozwiazanie[] = new int[kwota+1];
		
		for(int i = 0; i <= kwota; ++i) {
			kwoty[i] = kwota;
			rozwiazanie[i] = -1;
		}
		kwoty[0] = 0;
		for(int i = 0; i < monety.size(); ++i) {
			if(monety.get(i) > kwota) continue;
			kwoty[monety.get(i)] = 1;
			rozwiazanie[monety.get(i)] = monety.get(i);
		}
		for(int i = 1; i <= kwota; ++i) {
			for(Integer moneta : monety) {	
				if( i - moneta >= 0) {
					if(kwoty[i-moneta] + 1 < kwoty[i]) {
						kwoty[i] = kwoty[i-moneta] + 1;
						rozwiazanie[i] = moneta;
					}
				}
			}
		}
		int i = kwota;
		if(rozwiazanie[i] == -1) {
			H.p("Brak mozliwosci wyplaty.");
			H.pn();
			return;
		}
		while(i > 0) {
			H.p(" " + rozwiazanie[i] + " ");
			i = i - rozwiazanie[i];
		}
		H.pn();
	}
	
	public static void autobusy(int n, int m, int skrzyzowania[][]) {
		int rozwiazania[][] = new int[n][m];
		char kierunki[][] = new char[n][m];
		for(int i = 0; i < n; ++i) {
			for(int j = 0; j < m; ++j) {
				rozwiazania[i][j] = 0;
				kierunki[i][j] = 'x';
			}
		}
		rozwiazania[0][0] = skrzyzowania[0][0];
		kierunki[0][0] = 'x';
		for(int k = 1; k < n + m; ++k) {
			int il = Math.min(n - 1, k);
			int jl = Math.min(m - 1, k);
			int i = il;
			int j = Math.max(k - (n-1), 0);
			while(i >= 0 && j <= jl) {
				if( i == 0 ) {
					rozwiazania[i][j] = rozwiazania[i][j-1] + skrzyzowania[i][j];
					kierunki[i][j] = '-';
				} else if( j == 0 ) {
					rozwiazania[i][j] = rozwiazania[i-1][j] + skrzyzowania[i][j];
					kierunki[i][j] = '|';
				} else {
					if(rozwiazania[i-1][j] > rozwiazania[i][j-1]) {
						kierunki[i][j] = '|';
					} else {
						kierunki[i][j] = '-';
					}
					rozwiazania[i][j] = Math.max(rozwiazania[i-1][j], rozwiazania[i][j-1]) + skrzyzowania[i][j];
				}
				i--;
				j++;
			}
		}
		H.p("Rozwiazanie: " + rozwiazania[n-1][m-1]);
		H.pn();
		wypiszSkzyzowania(rozwiazania);
		wypiszKierunki(kierunki);
	}
	
	public static int[][] getRandomSkrzyzowania(int n, int m) {
		int skrzyzowania[][] = new int[n][m];
		Random r = new Random();
		for(int i = 0; i < n; ++i) {
			for(int j = 0; j < m; ++j) {
				skrzyzowania[i][j] = r.nextInt(10);
			}
		}
		return skrzyzowania;
	}
	
	public static void wypiszSkzyzowania(int skrzyzowania[][]) {
		for(int i = 0; i < skrzyzowania.length; ++i) {
			for(int j = 0; j < skrzyzowania[0].length; ++j) {
				H.p("" + skrzyzowania[i][j] + " ");
			}
			H.pn();
		}
	}

	public static void wypiszKierunki(char kierunki[][]) {
		for(int i = 0; i < kierunki.length; ++i) {
			for(int j = 0; j < kierunki[0].length; ++j) {
				H.p("" + kierunki[i][j] + " ");
			}
			H.pn();
		}
	}
	
	public static void main(String[] args) throws Exception {
		List<Integer> monety = new ArrayList<Integer>();
		monety.add(2);
		monety.add(5);
		monety.add(10);
		monety.add(12);
		obliczReszte(monety, 99);
		
		int n = 5;
		int m = 6;
		int skrzyzowania[][] = getRandomSkrzyzowania(n, m);
		wypiszSkzyzowania(skrzyzowania);
		autobusy(n, m, skrzyzowania);
	}
	
}
