import org.code.neighborhood.*;

public class backgroundPainter extends PainterPlus {


  // method for painter to paint background 
  public void backgroundPaint(String color) {
    setPaint(500); //set paint bucket so code can run

    /*
    use integer so code can be more efficient
    better solution rather than copy and pasting code constantly
    less lines than if a while loop was used for the other while loops
    */
    int x=0; 
    paint(color);
    while(canMove()){
      move();
      paint(color);
    }

    while (x<7) {
    turnRight();
    move();
    paint(color);
    turnRight();
    while(canMove()){
      move();
      paint(color);
    }
    turnLeft();
    move();
    paint(color);
    turnLeft();
    while(canMove()){
      move();
      paint(color);
    }
      x++;
    }
     turnRight();
    move();
    paint(color);
    turnRight();
    while(canMove()){
      move();
      paint(color);
    }
}
  }
