int N = 20;
float pozycje[][] = new float[N][2];
float kierunki[][] = new float[N][2]; 

void setup() {
  size(300,300);
  for(int i = 0; i < N; ++i) {
     pozycje[i][0] = random(width);
     pozycje[i][1] = random(height);
     kierunki[i][0] = random(-1,1);
     kierunki[i][1] = random(-1,1);
  }
}

void draw() {
  background(0);
  for(int i = 0; i < N; ++i) {
   pozycje[i][0] += kierunki[i][0];
   pozycje[i][1] += kierunki[i][1];
   if(pozycje[i][0] <= 0 || pozycje[i][0] >= width) {
     kierunki[i][0] *= -1;
   }
   if(pozycje[i][1] <= 0 || pozycje[i][1] >= height) {
     kierunki[i][1] *= -1;
   }
   fill(255,255,0);
   ellipse(pozycje[i][0], pozycje[i][1], 10, 10); 
  }
}