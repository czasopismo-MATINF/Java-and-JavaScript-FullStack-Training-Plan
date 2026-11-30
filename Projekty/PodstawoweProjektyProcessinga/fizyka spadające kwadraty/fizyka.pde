import shiffman.box2d.*;
import org.jbox2d.common.*;
import org.jbox2d.dynamics.joints.*;
import org.jbox2d.collision.shapes.*;
import org.jbox2d.collision.shapes.Shape;
import org.jbox2d.common.*;
import org.jbox2d.dynamics.*;
import org.jbox2d.dynamics.contacts.*;
import java.util.ArrayList;

Box2DProcessing box2d;

ArrayList<MyBody> objects = new ArrayList<MyBody>();

Body body;
Body boundary;

void setup() {
  size(400,300);
  smooth();
  
  box2d = new Box2DProcessing(this);
  box2d.createWorld();
  
  BodyDef bbd = new BodyDef();
  bbd.position.set(box2d.coordPixelsToWorld(width/2,height-10));
  bbd.type = BodyType.STATIC;
  
  boundary = box2d.createBody(bbd);
  
  PolygonShape bps = new PolygonShape();
  float w = box2d.scalarPixelsToWorld(width/2);
  float h = box2d.scalarPixelsToWorld(1);
  bps.setAsBox(w,h);
  
  FixtureDef bf = new FixtureDef();
  bf.shape = bps;
  bf.density = 1.0;
  boundary.createFixture(bf);
}

void draw() {
  background(255);
  box2d.step();

  for(MyBody body : objects) {
     body.display(); 
  }

  Vec2 pos = box2d.getBodyPixelCoord(boundary);
  pushMatrix();
  translate(pos.x,pos.y);
  fill(175);
  stroke(0);
  rectMode(CENTER);
  rect(0,0,width,2);
  popMatrix();


}

void mouseClicked() {
   objects.add(new MyBody()); 
}