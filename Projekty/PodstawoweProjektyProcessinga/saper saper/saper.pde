PImage mineImages[] = new PImage[9];
PImage bombaImage;
PImage flagImage;
PImage pytajnikImage;
PImage lostImage;
PImage winImage;

float BOX_X = 30;
float BOX_Y = 30;

float WIDTH = 0;
float HEIGHT = 0;

/*
dokonczyc - zakonczenie gry wygrana i obraz wygranej
*/

Plansza plansza = new Plansza(8,8);

void keyReleased() {
  if(keyCode == 16 || keyCode == 82) {
   plansza = new Plansza(8,8); 
  }
}

void setup() {
  WIDTH = 240;
  HEIGHT = 240;
  size(240, 240);
  mineImages[0] = null;
  mineImages[1] = loadImage("1.png");
  mineImages[2] = loadImage("2.png");
  mineImages[3] = loadImage("3.png");
  mineImages[4] = loadImage("4.png");
  mineImages[5] = loadImage("5.png");
  mineImages[6] = loadImage("6.png");
  mineImages[7] = loadImage("7.png");
  mineImages[8] = loadImage("8.png");
  bombaImage = loadImage("bomba.png");
  flagImage = loadImage("flaga.png");
  pytajnikImage = loadImage("question.jpg");
  lostImage = loadImage("lost.jpg");
  winImage = loadImage("winner.png");
}

void draw() {
  background(255);
  plansza.displayProcessing();
}

void mouseClicked() {
  if(plansza.getState() == 4) {
     return; 
  }
  if(plansza.getState() == 3) {
     plansza.setState(4);
     return;
  }
  if(plansza.getState() == 2) {
   return; 
  }
  if(plansza.getState() == 1) {
   plansza.setState(2);
   return;
  }
  int i = (int) (mouseX / BOX_X);
  int j = (int) (mouseY / BOX_Y);
  if(mouseButton == LEFT) plansza.leftMouseClicked(j,i);
  if(mouseButton == RIGHT) plansza.rightMouseClicked(j,i);
}