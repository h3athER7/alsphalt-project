import org.code.neighborhood.*;

public class eyesPainter extends PainterPlus {

  /* 
  method for moving to start painting the right eye
  use integers so no need to spam code
  */
  public void moveToRight() {
    int i=0;
    int u=0;
  // if is facing east, move forward three spaces
    if (isFacingEast()) {
      while (i<3) {
        move(); 
        i++;
    }
    }
    turnRight(); // after moving forward three times, turn right to start moving south

    /*
    if is facing south, move forward eight spaces
    to get to starting point for painting eye
      */
    if(isFacingSouth()) {
      while (u<8) {
      move();
      u++;
      }
    }
  }


  // method for painting right eye
  public void paintRightEye() {
    setPaint(20); // set paint bucket so code can run

    // paint three white spaces down
    paint("white");
    move();
    paint("white");
    move();
    paint("white");
    move();
    paint("white");
    turnLeft(); //turn for next white spaces

    // paint three white spaces after turning
    paint("white");
    move();
    paint("white");
    move();
    paint("white");
    turnLeft(); //turn for next white spaces

    // paint three white spaces after turning
    move();
    paint("white");
    move();
    paint("white");
    move();
    paint("white");
    turnLeft(); //turn for painting one more white space

    // paint last white space
    move();
    paint("white");
    turnLeft(); // turn for painting black for eye
    move();

    // paint two black spaces
    paint("black");
    move();
    paint("black");
  }


  /* 
  method to move painter to starting position for painting left eye
  use integers to avoid constant copy and pasting
  */
  public void moveToLeft() {
    int x=0;
turnLeft();
    while(x<6) {
      move();
      x++;
    }
    turnLeft();
  }
    
// method for painting left eye
  public void paintLeftEye() {
    setPaint(20);

/*
    repetition of right eye
    so same steps as white spaces and black spaces
      */
    paint("white");
    move();
    paint("white");
    move();
    paint("white");
    turnRight();
    move();
    paint("white");
    move();
    paint("white");
    turnRight();
    move();
    paint("white");
    move();
    paint("white");
    move();
    paint("white");
    turnRight();
    move();
    paint("white");
    move();
    paint("white");
    turnRight();
    move();
    turnRight();
    move();
    turnLeft();
    paint("black");
    move();
    paint("black");
    

}

}