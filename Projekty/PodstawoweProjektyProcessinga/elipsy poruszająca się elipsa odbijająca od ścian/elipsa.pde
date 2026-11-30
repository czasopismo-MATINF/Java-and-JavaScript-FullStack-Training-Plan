float posx = width;
float posy = height;
float dx = 1;
float dy = 1;

int counter = 0;
void setup() {
  size(200,200);
  posx = width/2;
  posy = height/2;
  dx = random(4);
  dy = random(4);
  println(posx,posy);
}

void draw() {
  background(0);
  fill(255,255,0);
  ellipse(posx,posy,20,20);
  posx+=dx;
  posy+=dy;
  if(posx > width && dx > 0) dx = -dx - random(-0.1,0.1);
  if(posx < 0 && dx < 0) dx = -dx + random(-0.1,0.1);
  if(posy > height && dy > 0) dy = -dy - random(-0.1,0.1);
  if(posy < 0 && dy < 0) dy = -dy + random(-0.1,0.1);
}

void mouseClicked() {
 dx = mouseX - posx;
 dy = mouseY - posy;
 dx *= 0.01;
 dy *= 0.01;
}