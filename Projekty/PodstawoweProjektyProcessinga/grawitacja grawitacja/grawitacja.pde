import shiffman.box2d.*;
import org.jbox2d.common.*;
import org.jbox2d.dynamics.joints.*;
import org.jbox2d.collision.shapes.*;
import org.jbox2d.collision.shapes.Shape;
import org.jbox2d.common.*;
import org.jbox2d.dynamics.*;
import org.jbox2d.dynamics.contacts.*;
import java.util.ArrayList;
import java.util.List;

Box2DProcessing box2d;
List<Gwiazda> niebo = new ArrayList<Gwiazda>();

void draw() {
  for(Gwiazda g1 : niebo) {
   for(Gwiazda g2 : niebo) {
      if(g1 != g2) {
         //g1 dziala na g2
         Vec2 pos1 = g1.body.getWorldCenter();
         Vec2 pos2 = g2.body.getWorldCenter();
         Vec2 force = pos1.sub(pos2);
         float distance = force.length();
         force.normalize();
         force.mulLocal(20.0f * g1.body.m_mass * g2.body.m_mass / (distance * distance));
         g2.body.applyForce(force, g2.body.getWorldCenter());
      }
   }
  }
  println(niebo.get(0).body.getWorldCenter().x);
  box2d.step();
  background(255);
  
  for(Gwiazda g : niebo) {
     g.display(); 
  }
}

void setup() {
  size(600,600);
  box2d = new Box2DProcessing(this);
  box2d.createWorld(); 
  for(int i = 0; i < 100; ++i) {
     niebo.add(new Gwiazda(random(width), random(height), 0.5, 3)); 
  }
  //niebo.add(new Gwiazda(random(width), random(height), 100, 12));
  box2d.setGravity(0,0);
}