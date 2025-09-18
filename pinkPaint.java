import org.code.neighborhood.*;

public class pinkPaint extends PainterPlus {


  // method for painter to move to starting position for pink paint fur
  public void moveToStart () {
    move();
    move();
    turnRight();
    moveFast();
    turnLeft();
  }

// method for painter to start painting fur
 public void paintFur(String color) { 
   setPaint(500); // set paint bucket so code can run

   // use of integers so lines of paint can be easier to code
   int a=0;
   int b=0;
   int c=0;
   int d=0;
    while (a<11) {
      move();
      paint(color);
      a++;
    }
    turnLeft();
   move();
   paint(color);
   turnRight();
   move();
   paint(color);
   turnLeft();
   move();
   paint(color);
   turnRight();
   move();
   turnLeft();
     while (b<5) {
     paint(color);
     move();
     b++;
     }
   paint(color);
   move();
   paint(color);
   turnLeft();
   move();
   paint(color);
   turnRight();
   move();
   paint(color);
   turnLeft();
   move();
   paint(color);
   turnRight();
   move();
   turnLeft();
    while (c<11) {
     paint(color);
     move();
     c++;
     }
    paint(color);
   turnLeft();
   move();
   turnRight();
   paint(color);
   move();
   paint(color);
   turnLeft();
   move();
   paint(color);
   turnRight();
   move();
   turnLeft();
   while (d<6) {
     paint(color);
     move();
     d++;
     }
   paint(color);
   turnLeft();
   move();
   turnRight();
   paint(color);
   move();
   paint(color);
   turnLeft();
   move();
   paint(color);
   turnRight();
   move();
   paint(color);
     }

  // method to move to position to paint right ear
public void moveToRightEar() {
  int a=0; // integer so while loop can repeat certain amount of times
  turnLeft();
  move();
  move();
  turnLeft();

// while loop for moving to first ear
  while(a<11) {
    move();
    a++;
  }  
}

  // method for painting right ear
  public void paintRightEar(String color){
    paint(color);
    move();
    paint(color);
    turnRight();
    move();
    turnLeft();
    move();
    paint(color);
    move();
    paint(color);
    turnRight();
    move();
    turnRight();
    paint(color);
    move();
    paint(color);
    move();
    paint(color);
    move();
    paint(color);
    turnRight();
    move();
    turnRight();
    paint("PapayaWhip");
    move();
    paint("PapayaWhip");
  }

  // method for moving to position to paint left ear
  public void moveToLeftEar(){
    turnRight();
    turnRight();
    move();
    turnLeft();
    move();
    move();
    move();
    move();
    turnLeft();
  }

  //method for painting left ear
  public void paintLeftEar(String color) {
    paint(color);
    move();
    paint(color);
    move();
    paint(color);
    move();
    paint(color);
    turnRight();
    move();
    paint(color);
    turnRight();
    move();
    paint(color);
    turnLeft();
    move();
    turnRight();
    move();
    paint(color);
    move();
    paint(color);
    turnRight();
    move();
    turnRight();
    paint("PapayaWhip");
    move();
    paint("PapayaWhip");
     }

  // method to complete mural and paint nose
  public void nose() {
    int x=0;
    turnRight();
    turnRight();
    while (x<8) {
      move();
      x++;
    }
    turnRight();
    move();
    move();
    paint("LightPink");
      move();
    paint("LightPink");
  }
  
}


