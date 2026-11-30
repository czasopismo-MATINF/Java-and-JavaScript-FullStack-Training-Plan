void setup() {
  size( 1366, 768 );
  //orientation( LANDSCAPE );
  background( 0, 0, 0 );
  ellipseCount = 16;
  for ( int i = 0; i < ellipseCount; i++ ) {
    float r = 0;
    float g = random( 250 );
    float b = 0;
    fill ( r, g, b );
    
    float posX = random( ewidth/2, width );
    float posY =  random( eheight/2, height );
    ellipse( posX, posY, eheight, ewidth );
    
    float vectorX = random( -10, 10 );
    float vectorY = random( -10, 10 );
    
    data[i][0] = r;
    data[i][1] = g;
    data[i][2] = b;
    data[i][3] = posX;
    data[i][4] = posY;
    data[i][5] = vectorX;
    data[i][6] = vectorY;
  }
}

float eheight = height/7;
float ewidth = eheight;

int ellipseCount;

float data[][] = new float[16][7];

void draw() {
  background( 0, 0, 0 );
  //System.out.println( "Cleared" );
  
  for ( int i = 0; i < ellipseCount; i++ ) { // Group
    //System.out.println( i );
    // Color
    fill( data[i][0], data[i][1], data[i][2] );
    
    // Ellipse Position
    float lastX = data[i][3];
    float lastY = data[i][4];
    float vX = data[i][5];
    float vY = data[i][6];
    
    // Ellipse X Movement
    if ( lastX + vX >= width || lastX + vX <= 0 ) {
      vX *= -1;
    }
    float newX = lastX + vX;
    
    // Ellipse Y Movement
    if ( lastY + vY >= height || lastY + vY <= 0 ) {
      vY *= -1;
    }
    float newY = lastY + vY;
    
    // Data Actualization
    data[i][3] = newX;
    data[i][4] = newY;
    data[i][5] = vX;
    data[i][6] = vY;
    
    // Ellipse Draw
    ellipse( newX, newY, ewidth, eheight );
  }
}
