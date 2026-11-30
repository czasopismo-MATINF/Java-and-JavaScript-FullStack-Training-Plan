void setup() {
  size(400, 500);
  for(int i = 0; i < rozmiar; ++i) {
    x[i] = width/2;
    y[i] = height/2;
  }
}

int rozmiar = 20;
float x[] = new float[rozmiar];
float y[] = new float[rozmiar];

void mouseMoved() {
  for(int i = 1; i < rozmiar; ++i) {
     float xp = x[i];
     float yp = y[i];
     x[i] += 0.1 * (x[i-1] - x[i]);
     y[i] += 0.1 * (y[i-1] - y[i]);
     if(Math.sqrt((x[i]-x[i-1])*(x[i]-x[i-1])+(y[i]-y[i-1])*(y[i]-y[i-1])) < 16) {
       x[i] = xp;
       y[i] = yp;
     }
  }
  x[0] += mouseX - x[0];
  y[0] += mouseY - y[0];
}

void draw() {
  background(212, 123, 12);
  for(int i = 0; i < rozmiar; ++i) {
    ellipse(x[i], y[i], 8, 8);  
  }
  
}