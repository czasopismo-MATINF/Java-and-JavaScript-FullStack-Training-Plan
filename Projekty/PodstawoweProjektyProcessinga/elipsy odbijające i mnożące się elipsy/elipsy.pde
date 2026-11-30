import java.util.List;
import java.util.LinkedList;

List<Ellipse> ellipses = new LinkedList<Ellipse>();

void setup() {
  size(400, 400);
  for(int i = 0; i < 5; ++i) {
    ellipses.add(
        new Ellipse(
        random(width), random(height), 
        15, 15, 
        0, (int) random(255), 0,
        random(-5,5), random(-5, 5), 100)
    );
  }
}

void mouseDragged() {
      ellipses.add(
        new Ellipse(
        mouseX, mouseY, 
        15, 15, 
        0, (int) random(255), 0,
        random(-5,5), random(-5, 5), 1)
    );
}

void draw() {
    background(255);
    List<Ellipse> removal = new LinkedList<Ellipse>();
    for(Ellipse eL : ellipses) {
      for(Ellipse eR : ellipses) {
        if(eL != eR && eL.closeTo(eR) && eL.hit && eR.hit) {
           removal.add(eL);
           removal.add(eR);
        }
      }
    }
    ellipses.removeAll(removal);
    for(Ellipse e : removal) {
      for(int i = 0; i < 4; ++i) {
        if(ellipses.size() < 200)
        ellipses.add(
            new Ellipse(
            e.x, e.y, 
            15, 15, 
            0, (int) random(255), 0,
            random(-5,5), random(-5, 5), 1)
        );
      }
    }
    removal = new LinkedList<Ellipse>();
    for(Ellipse e : ellipses) {
        if(e.hitCounter > e.maxHitCounter) {
          removal.add(e);
      }
    }
    ellipses.removeAll(removal);
    for(Ellipse e : ellipses) {
      e.animate(width, height);
      e.draw();
    }
}
