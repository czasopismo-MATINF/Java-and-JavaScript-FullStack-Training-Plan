package dziedziczenie.figury;

public abstract class Figura2D extends Figura {

	protected double x;
	protected double y;
	
	public void shiftX(double x) {
		this.x += x;
	}
	public void shiftY(double y) {
		this.y += y;
	}
	public abstract void scale(double scale);
	public void print() {
		System.out.println("Position: " + x + " " + y + ".");
	}
	public abstract boolean isInside(double x, double y);
	public abstract double getArea();
	
	
}
