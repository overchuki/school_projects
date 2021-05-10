import javax.swing.*;

public class Bullet {

    //bullet class with variables for bullets and their setters and getters
    private int xPos;
    private int yPos;
    private int xDir;
    private int yDir;
    private int damage;
    private int width;
    private int height;
    private String type;
    private ImageIcon icon;

    public Bullet(int x, int y, int d,int xD, int yD, String t,int w,int h){
        xPos=x;
        yPos=y;
        damage=d;
        xDir=xD;
        yDir=yD;
        type=t;
        width=w;
        height=h;
    }

    public String getType(){
        return type;
    }

    public int getxPos() {
        return xPos;
    }

    public void setxPos(int x) {
        xPos = x;
    }

    public int getyPos() {
        return yPos;
    }

    public void setyPos(int y) {
        yPos = y;
    }

    public int getxDir() {
        return xDir;
    }

    public void setxDir(int x) {
        xDir = x;
    }

    public int getyDir() {
        return yDir;
    }

    public void setyDir(int y) {
        yDir = y;
    }

    public int getDamage() {
        return damage;
    }

    public ImageIcon getIcon() {
        return icon;
    }

    public void setIcon(ImageIcon i) {
        icon = i;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
}