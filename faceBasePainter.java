import org.code.neighborhood.*;
public class faceBasePainter extends PainterPlus {

  /*
  method for moving to start to paint base color of face
  use integers to avoid copy and pasting move(); constantly
  */
  public void moveToBase() {
    int x=0;
    move();
    turnRight();
    while (x<8) {
      move();
      x++;
    }
  }

  /*
  method for allowing painter to start painting face
use integers to avoid spaming move(); so many times
  */
  public void paintFaceBase(String color) {
    setPaint(300); // set paint bucket so code can run

    /*
    multiple integers for each column to paint rows
    more efficient can creating a million lines
    many while loops for integers so painter can paint columns easily
      */
    int a=0;
    int b=0;
    int c=0;
    int d=0;
    int e=0;
    int f=0;
    int g=0;
    int h=0;
    int i=0;
    int j=0;
    int k=0;
    int l=0;
    int m=0;
    int n=0;

    while(a<5) {
      paint(color);
      move();
      a++;
    }
    turnLeft();
    move();
    turnLeft();
    while(b<7) {
      paint(color);
      move();
      b++;
    }
    turnRight();
    move();
    turnRight();
    while(c<9) {
      paint(color);
      move();
      c++;
    }
    turnLeft();
    move();
    turnLeft();
    move();
      while(d<9) {
      paint(color);
      move();
      d++;
    }
        turnRight();
    move();
    turnRight();
    move();
      while(e<9) {
      paint(color);
      move();
      e++;
    }
        turnLeft();
    move();
    turnLeft();
    move();
      while(f<9) {
      paint(color);
      move();
      f++;
    }
    turnRight();
    move();
    turnRight();
    move();
      while(g<9) {
      paint(color);
      move();
      g++;
    }
    turnLeft();
    move();
    turnLeft();
    move();
      while(h<9) {
      paint(color);
      move();
      h++;
    }
        turnRight();
    move();
    turnRight();
    move();
      while(i<9) {
      paint(color);
      move();
      i++;
    }
        turnLeft();
    move();
    turnLeft();
    move();
      while(j<9) {
      paint(color);
      move();
      j++;
    }
    turnRight();
    move();
    turnRight();
    move();
      while(k<9) {
      paint(color);
      move();
      k++;
    }
    turnLeft();
    move();
    turnLeft();
    move();
      while(l<9) {
      paint(color);
      move();
      l++;
    }
turnRight();
    move();
    turnRight();
    move();
    move();
    while(m<7) {
      paint(color);
      move();
      m++;
    }
    turnLeft();
      move();
    turnLeft();
    move();
    move();
        while(n<5) {
      paint(color);
      move();
      n++;
    }
  }


}