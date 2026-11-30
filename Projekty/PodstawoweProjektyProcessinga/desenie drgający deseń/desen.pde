void setup() {
 size(300,300);
}

void draw() {
  
  background(255,255,0);
  
  for(int i = 0; i < 7; ++i) {
   
    for(int j = 0; j < 10; ++j) {
       ellipse(30 + j * 20 + random(5), 30 + i * 20 + random(5), 10,10); 
    }
    
  }
  
}