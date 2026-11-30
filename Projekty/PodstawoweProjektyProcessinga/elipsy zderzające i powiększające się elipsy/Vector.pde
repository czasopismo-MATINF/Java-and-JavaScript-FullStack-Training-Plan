class Vector {
  
  private float x;
  private float y;
  
  public Vector(float x, float y) {
    
    this.x = x;
    this.y = y;
  }
  
    public float getX() {
    return x;
  }

  public float getY() {
    return y;
  }
  
  public Vector (boolean mode, float max, float min) {
    
    if ( mode == false) {
      this.x = 0;
      this.y = 0;
    }
    else {
      
    
    Random random = new Random();
    this.x = random.nextFloat() * max - min;
    this.y = random.nextFloat() * max - min;  
    }
  }
    
    public void shift(Vector vector) {
      this.x +=vector.x;
      this.y +=vector.y;
    }
    
    public void reverseX() {
      this.x = - this.x;
  }
  
  public void reverseY() {
    this.y = - this.y;
  }
}