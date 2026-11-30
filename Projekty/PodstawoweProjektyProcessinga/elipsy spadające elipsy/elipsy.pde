import java.util.List;
import java.util.LinkedList;

List<Ellipse> ellipses = new LinkedList<Ellipse>();

void draw() {
  background(255);
  
  if(random(0, 100) < 1) {
   ellipses.add(new Ellipse(random(width), 0, 15, 15, 0, (int) random(255), 0, 0, random(5), 1));
  }
  List<Ellipse> removal = new LinkedList<Ellipse>();
  for(Ellipse e : ellipses) {
     if(e.hitCounter >= 1) {
       removal.add(e);
     }
  }
  ellipses.removeAll(removal);
  for(Ellipse e : ellipses) {
   e.animate(width, height);
   e.draw();
  }
}

void setup() {
  size(400,400);
}
