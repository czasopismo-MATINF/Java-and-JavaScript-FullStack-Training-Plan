import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.HashSet;

int plansza[][] = {{0,0,0}, {0,0,0}, {0,0,0}};
int current = 1;

  public int wygrana(int plansza[][]) {
    int pola[][][] = {
        {{0,0}, {1,0}, {2,0}},
        {{0,1}, {1,1}, {2,1}},
        {{0,2}, {1,2}, {2,2}},
        {{0,0}, {0,1}, {0,2}},
        {{1,0}, {1,1}, {1,2}},
        {{2,0}, {2,1}, {2,2}},
        {{0,0}, {1,1}, {2,2}},
        {{0,2}, {1,1}, {2,0}}
    };
    for(int i = 0; i < pola.length; ++i) {
      List<Integer> znaki = new LinkedList<Integer>();
      for(int j = 0; j < 3; ++j) {
        znaki.add(plansza[pola[i][j][0]][pola[i][j][1]]);
      }
      if(new HashSet<Integer>(znaki).size() == 1) {
        if(znaki.get(0) > 0) {
          return znaki.get(0);
        }
      }
    }
    return 0;
  }
  
void mouseClicked() {
  int i = (int) (mouseX / 150);
  int j = (int) (mouseY / 150);
  if(plansza[i][j] == 0) { 
    plansza[i][j] = current;
    if(current == 1) {
      current = 2;
    } else {
      current = 1;
    }
  }
}


void narysujKolko(float x, float y) {
  ellipse(x,y, 60, 60);  
}

void narysujKrzyzyk(float x, float y) {
  line(x-30,y-30, x+30, y+30);
  line(x-30,y+30, x+30, y-30);
}

void narysujPlansze() {
  line(150, 0, 150, 450);
  line(300, 0, 300, 450);
  line(0, 150, 450, 150);
  line(0, 300, 450, 300);
  for(int i = 0; i < 3; ++i) {
   for(int j = 0; j < 3; ++j) {
      if(plansza[i][j] == 1) {
        narysujKolko(150/2+i*150,150/2+j*150); 
      } else if(plansza[i][j] == 2) {
        narysujKrzyzyk(150/2+i*150,150/2+j*150); 
      }
   }
  }
}

void resetujPlansze() {
  plansza = new int[][] {{0,0,0}, {0,0,0}, {0,0,0}};  
}

void draw() {
  background(123,134,193);
  narysujPlansze();  
  if(wygrana(plansza) > 0) {
   resetujPlansze(); 
  }
}

void setup() {
 size(450, 450); 
 strokeWeight(10);
 fill(123,134,193);
}