import java.awt.*;

public class Star {

    //star class that controls each star in the background
    private int x;
    private int y;
    private int yDir;
    private int size;
    private Color color;
    private int minColor;

    public Star(int xP, int yP, int s){
        x=xP;
        y=yP;
        size=s;
        yDir=size/5;
        minColor=100+size;
    }

    public int getMinColor(){
        return minColor;
    }

    public void setColor(Color c){
        color=c;
    }

    public Color getColor() {
        return color;
    }

    public int getSize() {
        return size;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y1) {
        y = y1;
    }

    public int getyDir() {
        return yDir;
    }
}
