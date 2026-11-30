void setup() {
  size(300, 300);
  for(int i = 0; i < liczbaElips; ++i) {
     x[i] = random(width);
     y[i] = random(height);
     vx[i] = random(5) - 2.5;
     vy[i] = random(5) - 2.5;
  }
}

int liczbaElips = 1000;
float x[] = new float[liczbaElips];
float y[] = new float[liczbaElips];
float vx[] = new float[liczbaElips];
float vy[] = new float[liczbaElips];

void draw() {
   background(0, 200, 0);
   for(int i = 0; i < liczbaElips; ++i) {
      ellipse(x[i], y[i], 10, 10); 
      x[i] += vx[i];
      y[i] += vy[i];
      if(x[i] < 0 || x[i] > width) vx[i] *= -1;
      if(y[i] < 0 || y[i] > height) vy[i] *= -1;
    }
}
