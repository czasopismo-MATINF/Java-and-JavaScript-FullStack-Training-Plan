class Gwiazda {
  
  BodyDef bodyDef;
  Body body;
  float size;
  
  public Gwiazda(float x, float y, float mass, float size) {
    this.size = size;
    float r = box2d.scalarPixelsToWorld(size);
    
    BodyDef bodyDef = new BodyDef();
    bodyDef.position.set(box2d.coordPixelsToWorld(x,y));
    bodyDef.type = BodyType.DYNAMIC;
    
    body = box2d.createBody(bodyDef);
    body.setLinearVelocity(new Vec2(random(-5,5), random(-5,5)));

    CircleShape shape = new CircleShape();
    shape.setRadius(r);    
    FixtureDef fixture = new FixtureDef();
    fixture.shape = shape;
    fixture.density = mass/(3.14*r*r);
    body.createFixture(fixture);
    
  }
  
  public void display() {
    Vec2 pos = box2d.getBodyPixelCoord(body);
    float a = body.getAngle();
    pushMatrix();
    translate(pos.x,pos.y);
    rotate(-a);
    fill(175);
    stroke(0);
    ellipse(0,0,2*size,2*size);
    popMatrix();
  }
  
}