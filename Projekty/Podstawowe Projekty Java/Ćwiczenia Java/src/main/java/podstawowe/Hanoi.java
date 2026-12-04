package podstawowe;

public class Hanoi {

	public static int getOther(int start, int end) {
		if(start == 0) {
			if(end == 1) {
				return 2;
			} else {
				return 1;
			}
		} else if(start == 1) {
			if(end == 0) {
				return 2;
			} else {
				return 0;
			}	
		} else {
			if(end == 0) {
				return 1;
			} else {
				return 0;
			}	
		}
	}
	
	public static void hanoi(int krazki, int start, int end) {
		if(krazki == 1) {
			System.out.println("Przenies ze " + start + " na " + end + ".");
		} else {
			hanoi(krazki - 1, start, getOther(start, end));
			System.out.println("Przenies ze " + start + " na " + end + ".");
			hanoi(krazki - 1,  getOther(start, end), end);
		}
	}
	
	public static void main(String[] args) {
		hanoi(4, 0, 2);
	}

}
