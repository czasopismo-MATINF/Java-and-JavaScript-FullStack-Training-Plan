public class Ellipse {

  public float x;
  public float y;
  public float height;
  public float width;
  public int r;
  public int g;
  public int b;
  public float vx;
  public float vy;
  public boolean hit;
  public int maxHitCounter;
  public int hitCounter;

  public Ellipse(float x, float y, float height, float width, int r, int g, int b, float vx, float vy, int hitCounter) {
    super();
    this.x = x;
    this.y = y;
    this.height = height;
    this.width = width;
    this.r = r;
    this.g = g;
    this.b = b;
    this.vx = vx;
    this.vy = vy;
    this.hit = false;
    this.hitCounter = 0;
    this.maxHitCounter = hitCounter;
  }

  public void draw() {
    fill(this.r, this.g, this.b);
    ellipse(this.x, this.y, this.width, this.height);
  }
  
  public void animate(float width, float height) {
     this.x += this.vx;
     this.y += this.vy;
     if((x < 0 && vx < 0) || (x > width && vx > 0)) {
       this.hit = true;
       ++hitCounter;
       vx *= -1;
     }
     if((y < 0 && vy < 0) || (y > height && vy > 0)) {
       vy *= -1;
       ++hitCounter;
       this.hit = true;
     }
  }
  
  public boolean closeTo(Ellipse el) {
    if(Math.sqrt(Math.pow(this.x-el.x, 2) + Math.pow(this.y - el.y, 2)) < 10) {
     return true; 
    }
    return false;
  }

}