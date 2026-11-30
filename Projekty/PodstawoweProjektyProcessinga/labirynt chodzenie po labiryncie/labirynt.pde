import java.util.List;
import java.util.Set;
import java.util.HashSet;
import java.util.Random;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Collections;
import pl.com.matinf.courses.java.basics.*;

float BOX_SIZE = 10.0;
int LABIRYNTH_SIZE = 10;
int BOX_R = 120;
int BOX_G = 120;
int BOX_B = 120;
int ZOOM_Z = 15;
int BOX_EDGE_R = 0;
int BOX_EDGE_G = 0;
int BOX_EDGE_B = 0;
int BOX_EDGE_WEIGHT = 1;
int CAMERA_INIT_Z = 350;
int PATH_R = 255;
int PATH_G = 0;
int PATH_B = 0;
int PATH_STROKE = 3;
float PATH_SPHERE_SIZE = 1.5;
float AVATAR_SPEED = 1.5;
float AVATAR_SIZE = 3.5;
int AVATAR_R = 0;
int AVATAR_G = 255;
int AVATAR_B = 0;

Labirynth labirynth;
List<WallBox> listOfBoxes;
List<Node> solution;

float avatarX;
float avatarY;

int moveX = 0;
int moveY = 0;

boolean isFinished = false;

void initGame() {
  labirynth = new Labirynth(LABIRYNTH_SIZE, LABIRYNTH_SIZE);
  labirynth.runGenerator(0,0);
  listOfBoxes = convertLabirynthToListOfBoxes();  
  cameraX = (int) (labirynth.getxSize() * BOX_SIZE);
  cameraY = (int) (labirynth.getySize() * BOX_SIZE);
  cameraZ = CAMERA_INIT_Z;
  resetAvatar();
  avatarX = BOX_SIZE;
  avatarY = BOX_SIZE;
  isFinished = false;
}

boolean isFinishedGame() {
   return avatarY >= BOX_SIZE * 2 * labirynth.getySize(); 
}

void setup() {
  size(700,700,P3D);
  initGame();
}

void draw() {
  if(isFinishedGame()) {
    initGame();
  }
  
  background(255);
  fill(BOX_R,BOX_G,BOX_B);
  stroke(BOX_EDGE_R, BOX_EDGE_G, BOX_EDGE_B);
  strokeWeight(BOX_EDGE_WEIGHT);
  printListOfBoxes();
  if(hPressed) {
     int avatarIntX = (int) Math.floor(avatarX/BOX_SIZE/2);
     int avatarIntY = (int) Math.floor(avatarY/BOX_SIZE/2);
     println(avatarIntX + " " + avatarIntY);
     solution = labirynth.findSolution(avatarIntX,avatarIntY);
     printSolution(solution);
  }
  
  avatarX += AVATAR_SPEED * moveX;
  avatarY += AVATAR_SPEED * moveY;
  if(isCollision()) {
    resetAvatar(); 
  }
  fill(AVATAR_R, AVATAR_G, AVATAR_B);
  noStroke();
  pushMatrix();
  translate(avatarX, avatarY, 0);
  sphere(AVATAR_SIZE);
  popMatrix();
  
  camera(cameraX,cameraY,cameraZ,cameraX,cameraY,0,0,1,0);
}

/**********************************************************/

boolean isCollision() {
  for(WallBox box : listOfBoxes) {
    float boxXMaxCoord = box.getX() * BOX_SIZE + BOX_SIZE/2;
    float boxXMinCoord = box.getX() * BOX_SIZE - BOX_SIZE/2;
    float boxYMaxCoord = box.getY() * BOX_SIZE + BOX_SIZE/2;
    float boxYMinCoord = box.getY() * BOX_SIZE - BOX_SIZE/2;
    float sphereXMaxCoord = avatarX + AVATAR_SIZE;
    float sphereXMinCoord = avatarX - AVATAR_SIZE;
    float sphereYMaxCoord = avatarY + AVATAR_SIZE;
    float sphereYMinCoord = avatarY - AVATAR_SIZE;
    if(
      (boxXMaxCoord >= sphereXMinCoord && boxXMinCoord <= sphereXMaxCoord)
      &&
      (boxYMaxCoord >= sphereYMinCoord && boxYMinCoord <= sphereYMaxCoord)
     ) {
       return true;
     }
  }
  return false;
}

void resetAvatar() {
  moveX = 0;
  moveY = 0;
  int avatarIntX = Math.round(avatarX/BOX_SIZE);
  int avatarIntY = Math.round(avatarY/BOX_SIZE);
  avatarX = avatarIntX * BOX_SIZE;
  avatarY = avatarIntY * BOX_SIZE;
}

/**********************************************************/

float getCoord(int c) {
  return c * BOX_SIZE * 2 + BOX_SIZE; 
}

void printSingleSolutionStep(int xs, int ys, int xe, int ye) {
 line(getCoord(xs), getCoord(ys), 0, getCoord(xe), getCoord(ye), 0);
}

void printFirstAndLastSolutionStep(int xs, int ys, int xe, int ye) {
 pushMatrix();
 translate(getCoord(xs), getCoord(ys), 0);
 sphere(PATH_SPHERE_SIZE);
 popMatrix();
 pushMatrix();
 translate(getCoord(xe), getCoord(ye), 0);
 sphere(PATH_SPHERE_SIZE);
 popMatrix();
}

void printSolution(List<Node> solution) {
  stroke(PATH_R,PATH_G,PATH_B);
  strokeWeight(PATH_STROKE);
  for(int index = 0; index < solution.size() - 1; ++index) {
    printSingleSolutionStep(
      solution.get(index).getxCoord(), solution.get(index).getyCoord(),
      solution.get(index + 1).getxCoord(), solution.get(index + 1).getyCoord()
    );
  }
  if(solution.size() > 0) {
    printFirstAndLastSolutionStep(
      solution.get(0).getxCoord(), solution.get(0).getyCoord(),
      solution.get(solution.size() - 1).getxCoord(), solution.get(solution.size() - 1).getyCoord()
    ); 
  }
}

/**********************************************************/

int oldMouseX;
int oldMouseY;

int cameraX = 0;
int cameraY = 0;
int cameraZ = CAMERA_INIT_Z;

int oldCameraX = 0;
int oldCameraY = 0;

boolean moveMode = false;
boolean hPressed = false;

void mouseClicked() {
  moveMode = !moveMode;
  oldMouseX = mouseX;
  oldMouseY = mouseY;
  oldCameraX = cameraX;
  oldCameraY = cameraY;
}

void mouseMoved() {
  if(!moveMode) return;
   cameraX = oldCameraX + (mouseX - oldMouseX);
   cameraY = oldCameraY + (mouseY - oldMouseY);
}

void keyPressed() {
   if(keyCode == 90) {
     cameraZ -= ZOOM_Z;
   }
   if(keyCode == 88) {
     cameraZ += ZOOM_Z;
   }
   if(keyCode == 72) {
      hPressed = !hPressed; 
   }
   if(keyCode == 37) {
     moveX = -1;
     moveY = 0;
   }
   if(keyCode == 38) {
     moveX = 0;
     moveY = -1;
   }
   if(keyCode == 39) {
     moveX = 1;
     moveY = 0;
   }
   if(keyCode == 40) {
     moveX = 0;
     moveY = 1;
   }
}

/**********************************************************/

class WallBox {
  private int x;
  private int y;
  
  public WallBox(int x, int y) {
   this.x = x;
   this.y = y;
  }
  
  public void drawBox() {
   pushMatrix();
   translate(x*BOX_SIZE, y*BOX_SIZE,0);
   box(BOX_SIZE,BOX_SIZE,BOX_SIZE);
   popMatrix();
  }
  
  public int getX() {
    return x;
  }
  
  public int getY() {
    return y; 
  }
}

void printListOfBoxes() {
 for(WallBox box : listOfBoxes) {
    box.drawBox(); 
 }
}

public List<WallBox> convertLabirynthToListOfBoxes() {
 List<WallBox> listOfBoxes = new ArrayList<WallBox>();
 List<String> lLS = labirynth.getLabirynthAsStringList(); 
 for(int i = 0; i < lLS.size(); ++i) {
  for(int j = 0; j < lLS.get(i).length(); ++j) {
     if(lLS.get(i).charAt(j) == '*') {
       boolean finalBox = (i == lLS.size() - 1 && j == lLS.size() - 2);
       if(!finalBox) {
         listOfBoxes.add(new WallBox(j,i));
       }
     }
  }
 }
 return listOfBoxes;
}

/**********************************************************/