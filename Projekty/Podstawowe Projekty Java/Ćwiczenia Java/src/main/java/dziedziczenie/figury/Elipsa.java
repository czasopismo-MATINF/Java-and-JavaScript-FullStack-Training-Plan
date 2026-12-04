package dziedziczenie.figury;

public class Elipsa extends Figura2D {

	protected double a;
	protected double b;
	
	public Elipsa(double a, double b) {
		this.a = a;
		this.b = b;
	}

	@Override
	public void scale(double scale) {
		this.a *= scale;
		this.b *= scale;
	}

	@Override
	public boolean isInside(double x, double y) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public double getArea() {
		// TODO Auto-generated method stub
		return 0;
	}
	
}
