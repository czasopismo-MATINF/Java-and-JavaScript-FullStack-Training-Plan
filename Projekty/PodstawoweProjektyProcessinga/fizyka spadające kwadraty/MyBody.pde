class MyBody {
  
  Body body;
  
  public MyBody() {
    
      BodyDef bd = new BodyDef();
      bd.position.set(box2d.coordPixelsToWorld(mouseX, mouseY));
      bd.type = BodyType.DYNAMIC;
      
      body = box2d.createBody(bd);
      
      PolygonShape ps = new PolygonShape();
      float box2Dw = box2d.scalarPixelsToWorld(10);
      float box2Dh = box2d.scalarPixelsToWorld(10);
      ps.setAsBox(box2Dw, box2Dh); 
      
      FixtureDef fd = new FixtureDef();
      fd.shape = ps;
      fd.density = 1.0;
      fd.friction = 0.1;
      body.createFixture(fd);
  }
  
  public void display() {
    Vec2 pos = box2d.getBodyPixelCoord(body);
    float a = body.getAngle();
    pushMatrix();
    translate(pos.x,pos.y);
    rotate(-a);
    fill(175);
    stroke(0);
    rectMode(CENTER);
    rect(0,0,20,20);
    popMatrix();
  }
  
  
}