public class Elipsa {

  private float rx;
  private float ry;

  private Kolor ellipseKolor;
  private Vector velocity;
  private Vector position;

  public Elipsa(float rx, float ry, float width, float max) {
    this.rx = rx;
    this.ry = ry;
    this.ellipseKolor = new Kolor(true);
    this.velocity = new Vector(true, max, max / 2);
    this.position = new Vector(true, width, 0);
  }

  public float getRX() {
     return rx; 
  }
  
  public void grow(float r) {
     this.rx += r;
     this.ry += r;
  }

  void move() {

    this.position.shift(this.velocity);

    if (this.position.x <0 ||this.position.x>= width) {
      this.velocity.reverseX();
    }
    if (this.position.y <0 ||this.position.y > width) {
      this.velocity.reverseY();
    }
  } 

  public void drawEllipse() {

    this.ellipseKolor.fillWith();
    ellipse(this.position.getX(), this.position.getY(), this.rx, this.ry);
  }
  
  public boolean isCollision(Elipsa e1) {
    return (
      Math.pow((e1.position.getX()-this.position.getX()), 2) 
      +
      Math.pow((e1.position.getY()-this.position.getY()), 2)
      ) <= Math.pow((e1.rx/2 + this.rx/2), 2);
  }

}