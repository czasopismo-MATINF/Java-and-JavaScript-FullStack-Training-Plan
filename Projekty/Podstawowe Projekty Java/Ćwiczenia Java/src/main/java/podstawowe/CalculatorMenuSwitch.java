package podstawowe;
import java.util.Scanner;

public class CalculatorMenuSwitch {

	public static void main(String[] args) {

		System.out.println("MENU:");
		double a;
		double b;
		System.out.println("Podaj liczby a i b:");
		System.out.print("a=");
		Scanner s = new Scanner(System.in);
		a = s.nextDouble();
		System.out.print("b=");
		b = s.nextDouble();
		
		System.out.println("1 - dodawanie");
		System.out.println("2 - odejmowanie");
		System.out.println("3 - mnozenie");
		System.out.println("4 - dzielenie");
		System.out.println("5 - modulo");
		System.out.print("wybor = ");
		int wybor = s.nextInt();
		
		switch(wybor) {
			case 1 : System.out.println("a+b = " + (a+b));
			break;
			case 2 : System.out.println("a-b = " + (a-b));
			break;
			case 3 : System.out.println("a*b = " + (a*b));
			break;
			case 4 : {
				if(b == 0) {
					System.out.println("b nie moze byc = 0.");
				} else {
					System.out.println("a/b = " + (a/b));
				}
			}
			break;
			case 5 : {
				if(b == 0) {
					System.out.println("b nie moze byc = 0.");
				} else {
					System.out.println("a%b = " + (a%b));
				}
			} break;
			default: System.out.println("Brak takiej opcji.");
		}

		s.close();
	}
	

}
