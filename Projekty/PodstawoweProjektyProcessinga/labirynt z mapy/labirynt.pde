
class Labirynt {
  
  private float size = 15;
  
  String sLab[] = {
    "***************",
    "   *   *   *   ",
    " *   *   *   **",
    "***************"
  };
  
  public void draw() {
    for(int i = 0; i < sLab.length; ++i) {
      for(int j = 0; j < sLab[i].length(); ++j) {
         if(sLab[i].charAt(j) == '*') {
           pushMatrix();
           translate(j*size, i*size,0);
           box(size,size,size);
           popMatrix();
         }
      }
    }
  }
}

class Ball {

  float dx = 0;
  float dy = 0;
  
  public void turn(int direction) {
     switch(direction) {
        case 0 : {
          dx = -1;
          dy = 0;
        } break;
        case 1 : {
          dx = 0;
          dy = -1;
        } break;
        case 2 : {
          dx = 1;
          dy = 0;
        }break;
        case 3 : {
          dx = 0;
          dy = 1;
        } break;
        default : {
          dx = dy = 0;
        }
     }
  }
  
  private float size = 3.5;
  private float x = -10;
  private float y = 0;
  private float speed = 0.5;
  
  public void draw() {
    x += dx * speed;
    y += dy * speed;
   pushMatrix();
   translate(x,y,0);
   sphere(size);
   popMatrix();
  }
  
}

float mX = mouseX;
float mY = mouseY;

void setup() {
  size(500,500, P3D);
  fill(165,123,34);

}

void mouseClicked() {
  mX = mouseX;
  mY = mouseY;
  draw();
}

Labirynt lab = new Labirynt();

float x = 0;
float y = 0;

Ball ball = new Ball();

void draw() {
  background(255);
  lights();
  camera(x,y,100,x,y,0,0,1,0);
  lab.draw();
  ball.draw();
}

void mouseMoved() {
 x = width * (mouseX - mX) / 500;
 y = height * (mouseY - mY) / 500;
}


void keyPressed() {
   println(keyCode); 
   if(keyCode == 37) {
    ball.turn(0); 
   }
   if(keyCode == 38) {
     ball.turn(1);
   }
   if(keyCode == 39) {
     ball.turn(2);
   }
   if(keyCode == 40) {
    ball.turn(3); 
   }
}