import org.code.neighborhood.*;

public class NeighborhoodRunner {
  public static void main(String[] args) {

eyesPainter ep=new eyesPainter();
smilePainter sp=new smilePainter();
faceBasePainter fp= new faceBasePainter();
backgroundPainter bp= new backgroundPainter();
    pinkPaint pp= new pinkPaint();

    // start with white background to create canvas for mural
    bp.backgroundPaint("white");
    // painter moves to position to start painting face
    fp.moveToBase();
    // painter paints color for face
    fp.paintFaceBase("PapayaWhip");
    // move painter to end corner
    fp.moveToCorner();
    // painter moves to position to start painting right eye
    ep.moveToRight();
    // painter paints right eye
    ep.paintRightEye();
    // painter moves to position to start painting left eye
    ep.moveToLeft();
    // painter paints left eye
    ep.paintLeftEye();
    // move painter to end corner
    ep.moveToCorner();
    // painter moves to position to start painting smile
    sp.moveToSmile();
    // painter paints smile
    sp.paintSmile();
    // move painter to end corner
    sp.moveToCorner();
    // painter moves to position to start painting fur
    pp.moveToStart();
    // painter paints pink fur
    pp.paintFur("HotPink");
    // painter moves to position to start right ear
    pp.moveToRightEar();
    // painter paints right ear
    pp.paintRightEar("HotPink");
    // painter moves to position to start painging left ear
    pp.moveToLeftEar();
    // painter paints left ear
    pp.paintLeftEar("HotPink");
    // painter moves to and paints nose
    pp.nose();
    //move painter to end corner
    pp.moveToCorner();
    
  }
}