import java.util.Random;
import java.util.LinkedList;
import java.util.HashSet;

int liczbaElips = 200;

LinkedList<Elipsa> elipsy = new LinkedList<Elipsa>();

void setup(){
 size(400,400); 
 for (int i =0; i < liczbaElips; i++){
   float r = 10 + random(20);
   elipsy.add(new Elipsa(r,r, width,4));
 }
}

void draw(){
  background(200,200,200);
  HashSet<Elipsa> toBeRemoved = new HashSet<Elipsa>();
  for(int i = 0; i < elipsy.size(); ++i) {
    for(int j = 0; j < elipsy.size(); ++j) {
       if(i < j && elipsy.get(i).isCollision(elipsy.get(j))) {
          Elipsa eBigger = null;
          Elipsa eSmaller = null;
          if(elipsy.get(i).getRX() < elipsy.get(j).getRX()) {
             eBigger = elipsy.get(j);
             eSmaller = elipsy.get(i);
          } else {
             eBigger = elipsy.get(i);
             eSmaller = elipsy.get(j);
          }
          toBeRemoved.add(eSmaller);
          eBigger.grow(eSmaller.getRX() * 0.1);
       }
    }
  }
  elipsy.removeAll(toBeRemoved);
  for (int i=0; i <elipsy.size(); i++){
    elipsy.get(i).move();
  }
  for (int i=0; i <elipsy.size(); i++){
    elipsy.get(i).drawEllipse();
  }
}







    