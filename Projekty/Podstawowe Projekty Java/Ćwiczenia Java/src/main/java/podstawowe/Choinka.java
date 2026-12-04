package podstawowe;

import java.util.Random;

public class Choinka {

	public static void main(String[] args) {
		int row = 0;
		for(int i = 0; i < 15; ++i) {
			if(i <= 11) {
				for(int j = 0; j < Math.exp(i * 0.3); ++j) {
					switch(row) {
						case 0 : System.out.print("+");
						break;
						default: System.out.print("*");
					}
				}
			} else {
				System.out.println("||");
			}
			System.out.println();
			++ row;
		}
	
	row = 0;
	Random r = new Random();
	for(int i = 0; i < 15; ++i) {
		if(i <= 11) {
			for(int j = 0; j < Math.exp(i * 0.3); ++j) {
				switch(row) {
					case 0 : System.out.print("+");
					break;
					default: {
						if(r.nextInt(10) < 2) {
							char z;
							switch(r.nextInt(3)) {
							case 0 : z = '$';
							break;
							case 1 : z = '^';
							break;
							default : z = '&';
							break;
							}
							System.out.print(z);
						} else 
							System.out.print("*");
					}
				}
			}
		} else {
			System.out.println("||");
		}
		System.out.println();
		++ row;
	}
}

}
