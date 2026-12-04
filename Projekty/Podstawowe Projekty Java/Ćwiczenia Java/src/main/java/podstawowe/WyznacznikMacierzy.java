package podstawowe;

public class WyznacznikMacierzy {

	public static double determinant(double macierz[][]) {
		double suma = 0.0;
		if(macierz.length == 1) {
			suma = macierz[0][0];
		} else {
			int j = 0;
			while(j < macierz.length) {
				double mala[][] = new double[macierz.length-1][macierz.length-1];
				for(int i = 1; i < macierz.length; ++i) {
					for(int k = 0; k < j; ++k) {
						mala[i-1][k] = macierz[i][k];
					}
					for(int k = j + 1; k < macierz.length; ++k) {
						mala[i-1][k-1] = macierz[i][k];
					}
				}
				suma += ((j%2==0)?1:-1)*macierz[0][j]*determinant(mala);
				++j;
			}

		}
		return suma;
	}
	
	public static void main(String[] args) {

		/*
		int tab[] = new int[100];
		int tab2[] = { 2,3,4,5,6};
		for(int a : tab) {
			
		}
		int tab2wym[][] = { { 2,3,4}, {2,3}, {2,3,4} };
		int tab2wym2[][] = new int[20][10];
		*/
		
		double macierz[][] = { {1,2}, {-4,-1} };
		System.out.println(determinant(macierz));
	}

}
