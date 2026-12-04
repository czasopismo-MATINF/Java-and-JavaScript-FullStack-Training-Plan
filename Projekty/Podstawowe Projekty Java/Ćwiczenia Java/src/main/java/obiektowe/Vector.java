package obiektowe;

public class Vector {

	private double x;
	private double y;
	
	public double getX() {
		return x;
	}
	public void setX(double x) {
		this.x = x;
	}
	public double getY() {
		return y;
	}
	public void setY(double y) {
		this.y = y;
	}
	
	public Vector(double x, double y) {
		this.x = x;
		this.y = y;
	}
	
	public Vector() {
		this.x = this.y = 0.0;
	}
	
	public Vector(double v) {
		this.x = this.y = v;
	}
	
	public Vector add(Vector v) {
		this.x += v.x;
		this.y += v.y;
		return this;
	}
	
	public Vector subtract(Vector v) {
		this.x -= v.x;
		this.y -= v.y;
		return this;
	}
	
	public Vector multiply(double z) {
		this.x *= z;
		this.y *= z;
		return this;
	}
	
	public String toString() {
		return "<" + this.x + "," + this.y + ">";
	}
	
	public double length() {
		return Math.sqrt(Math.pow(this.x, 2) + Math.pow(this.y, y));
	}
	
	public double scalar(Vector v2) {
		return this.x * v2.x + this.y * v2.y;
	}
	
	public static void main(String args[]) {
		Vector v1 = new Vector(2, 1);
		Vector v2 = new Vector(1, 1);
		System.out.println(v1.add(v1).length());
	}
	
}
