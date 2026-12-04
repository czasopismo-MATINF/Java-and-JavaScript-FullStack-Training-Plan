package dziedziczenie.figury;

public abstract class Trojkat extends Figura2D {

	protected double a;
	protected double h;
	
	public Trojkat(double a, double h) {
		this.a = a;
		this.h = h;
	}
	public void scale(double scale) {
		this.a *= scale;
		this.h *= scale;
	}
	public double getArea() {
		return 0.5 * a * h;
	}
	
}
