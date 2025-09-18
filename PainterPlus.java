import org.code.neighborhood.*;
public class PainterPlus extends Painter {

    public void turnRight() {
      turnLeft();
      turnLeft();
      turnLeft();
    }

  public void takeAllPaint() {
    while (isOnBucket()) {
      takePaint();
    } }

public void moveFast() {
  while(canMove()) {
    move();
  }
}

  public void paintToEmpty(String color) {
    while(hasPaint()) {
      paint("white");
      move();
    }
  }

  public void paintDonut(String color) {
    while(hasPaint()) {
      move();
      paint("white");
      turnRight();
      move();
      paint("white");
    }
  }

  /*
  method i added so painters can move to 
  corner instead of staying at the same spot 
  */
 public void moveToCorner() {
   if (isFacingNorth()) {
     moveFast();
     turnLeft();
     moveFast();
     turnLeft();
     moveFast();
   }
   if(isFacingEast()) {
     moveFast();
     turnRight();
     moveFast();
     turnRight();
     moveFast();
   }
   if(isFacingSouth()) {
     moveFast();
     turnRight();
     moveFast();
   }
   if(isFacingWest()) {
     moveFast();
     turnLeft();
     moveFast();
   }
 }
  
}

