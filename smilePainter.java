import org.code.neighborhood.*;


public class smilePainter extends PainterPlus {

  //method for moving to starting position for painting smile
  public void moveToSmile() {
turnRight();

    // if facing south, move to bottom
    if (isFacingSouth()) {
    moveFast();
    }
    turnLeft();

    // if facing east, move forward two spaces
    if (isFacingEast()) {
      move();
      move();
    }
    turnLeft();

    /* if facing north, move forward three spaces
     to starting point for painting smile
    */
      if (isFacingNorth()) {
        move();
        move();
        move();
        
      }
   
    }

/*
  method for painter to start painting smile
  use integers to avoid copy and pasting the same "move(); paint("black");"
  */
  public void paintSmile() {
    setPaint(20); // set paint bucket
    int x=0;
    turnRight();
    paint("black");
    move();
    turnRight();
    move();
    turnLeft();

    // while loop to make painter paint black 10 spaces
    while (x<10) {
      paint("black");
      move();
      x++;
    }
 turnLeft();
    move();
    paint("black");  
  }

  }
