import java.util.Random;

public class Color {
  private int r;
  private int g;
  private int b;
  public Color(int r, int g, int b) {
    super();
    this.r = r;
    this.g = g;
    this.b = b;
  }
  public Color(boolean mode) {
    if (mode == false) {
      this.r = 255;
      this.g = 255;
      this.b = 255;
    } else {
      Random random = new Random();
      this.r = 0;
      this.g = random.nextInt(255);
      this.b = 0;
    }
  }
  public Color() {
    Random random = new Random();
    this.r = 0;
    this.g = random.nextInt(255);
    this.b = 0;
  }

  public void fillWith() {
    fill(r,g,b);
  }
  
}

/********************************************************/

public class Vector {
  private float x;
  private float y;
  public float getX() {
    return x;
  }
  public float getY() {
    return y;
  }
  public void reverseX() {
     this.x = -this.x; 
  }
  public void reverseY() {
     this.y = -this.y; 
  }
  public Vector(float x, float y) {
    super();
    this.x = x;
    this.y = y;
  }
  public Vector(boolean mode, float max, float min) {
    if(mode == false) {
      this.x = 0;
      this.y = 0;
    } else {
      Random random = new Random();
      this.x = random.nextFloat() * max - min;
      this.y = random.nextFloat() * max - min;
    }
  }
  
  public void shift(Vector vector) {
    this.x += vector.x;
    this.y += vector.y;
  }
  
  
}

/*******************************************************/

public class Ellipse {
  private float rx;
  private float ry;
  private Color ellipseColor;
  private Vector velocity;
  private Vector position;
  
  public void move() {
    this.position.shift(this.velocity);
    if(this.position.getX() < 0 || this.position.getX() > width) {
       this.velocity.reverseX(); 
    }
    if(this.position.getY() < 0 || this.position.getY() > height) {
       this.velocity.reverseY(); 
    }
  }
  
  public Ellipse(float rx, float ry, float max) {
    this.rx = rx;
    this.ry = ry;
    this.ellipseColor = new Color(true);
    this.velocity = new Vector(true, max, max/2);
    this.position = new Vector(true, max, 0);
  }
  public Ellipse(float rx, float ry, float width, float max) {
    this.rx = rx;
    this.ry = ry;
    this.ellipseColor = new Color(true);
    this.velocity = new Vector(true, max, max/2);
    this.position = new Vector(true, width, 0);
  }
  
  public void drawEllipse() {
    this.ellipseColor.fillWith();
    ellipse(this.position.getX(), this.position.getY(), this.rx, this.ry);
  }
  
}


/*************************************************/

Ellipse elipsy[] = new Ellipse[20];

void setup() {
  size(500,500);
  for(int i = 0; i < 20; ++i) {
     float rozmiar = 5 + random(30);
     elipsy[i] = new Ellipse(rozmiar,rozmiar,width,10); 
  }
}

void draw() {
  background(255,255,0);
  for(int i = 0; i < 20; ++i) {
   elipsy[i].move(); 
  }
  for(int i = 0; i < 20; ++i) {
   elipsy[i].drawEllipse(); 
  }
}
