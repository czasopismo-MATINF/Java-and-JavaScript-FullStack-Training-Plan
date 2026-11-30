void setup() {
  size(400, 400);  
}

float x = 0;
float y = 0;

void mouseClicked() {
  
}

void draw() {
  background(255,0,0);
  x = x + 0.1f*(mouseX-x);
  y = y + 0.1f*(mouseY-y);
  ellipse(x, y, 20, 20);
}