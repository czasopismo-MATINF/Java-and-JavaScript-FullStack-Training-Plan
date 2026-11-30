class Kolor {
  
  private int r;
  private int g;
  private int b;
  
  
  public Kolor(int r, int g, int b) {
    super();
    this.r = r;
    this.g = g;
    this.b = b;
  }
  
  public Kolor (boolean mode) {
    if (mode = false) {
      this.r = 255;
      this.g = 255;
      this.b = 255;
    }
    else {
      Random random = new Random();
      this.r = 0;
      this.g = random.nextInt(255);
      this.b = 0;
    }
  }
  
  public void fillWith() {
    fill(r, g, b); 
  }

}
