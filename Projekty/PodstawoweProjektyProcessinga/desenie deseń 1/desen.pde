int wiersze = 15;
int kolumny = 17;

void setup() {
  size(500,500);
}

void draw() {
  background(255);
  int z = 0;
  for(int i = 1; i <= wiersze; ++i) {
   for(int j = 1; j <= kolumny; ++j) {
    //wyswietlenie elipsy w kracie na miejscu i j
    z++;
    if(z % 2 == 0) {
      ellipse(j*20, i * 20, 20,20);
    } else {
      rect(j*20, i * 20, 20,20);
    }
    
   }
  }
}