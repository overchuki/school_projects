import java.awt.image.BufferedImage;

public class Ship {

    //ship class that stores all of the ship's variables

    private int health;
    private int width;
    private int initialHealth;
    private int height;
    private int xPos;
    private int finalX;
    private int finalY;
    private int yPos;
    private int xDir;
    private int yDir;
    private int currentPoint=1;
    private int bulletTimer;
    private Point[] path;
    private String type;
    private BufferedImage icon=null;

    //constructor to initiate all the variables
    public Ship(int x, int y, int hea, int w, int hei, String t,int fX,int fY,int yD, int xD,int sizeOfPath){
        health=hea;
        initialHealth=hea;
        width=w;
        height=hei;
        type=t;
        xPos=x;
        yPos=y;
        finalX=fX;
        finalY=fY;
        xDir=xD;
        yDir=yD;
        setRandomBulletTimer(150,210);
        path=new Point[sizeOfPath];
        path[0]=new Point(x,y);
    }

    //creates a random timer to stagger the bullets the ship shoots randomly
    public void setRandomBulletTimer(int min, int max){
        bulletTimer=min+(int)(Math.random()*(max-min));
    }

    //lowers the timer
    public void lowerBulletTimer(){
        bulletTimer--;
    }

    //returns the timer
    public int getBulletTimer(){
        return bulletTimer;
    }

    //sets the path of the leader ship coming from the right
    public void setPointsBasicRight(){
        path[1]=new Point(finalX+1000,finalY+800);
        path[2]=new Point(finalX+500,finalY+500);
        path[3]=new Point(finalX+400,finalY+200);
        path[4]=new Point(finalX,finalY);
    }

    //sets the path of the leader ship coming from the left
    public void setPointsBasicLeft(){
        path[1]=new Point(finalX-1000,finalY+800);
        path[2]=new Point(finalX-500,finalY+500);
        path[3]=new Point(finalX-400,finalY+200);
        path[4]=new Point(finalX,finalY);
    }

    //sets the paths of the other ships
    public void setPointsOffLeaderBasic(Point one, Point two, Point three){
        path[1]=one;
        path[2]=two;
        path[3]=three;
        path[4]=new Point(finalX,finalY);
    }

    //sets the path of the boss
    public void setPointsBossEasy(){
        path[1]=new Point(finalX,finalY);
        path[2]=new Point(100,finalY+100);
        path[3]=new Point(finalX,finalY+200);
        path[4]=new Point(900,finalY+100);
    }

    //initial health is the maxHealth of the ship
    public int getInitialHealth(){
        return initialHealth;
    }

    //setters and getters for all variables
    public void setHealth(int h){
        health=h;
    }

    public int getHealth(){
        return health;
    }

    public int getWidth(){
        return width;
    }

    public int getHeight(){
        return height;
    }

    public String getType(){
        return type;
    }

    public void setIcon(BufferedImage i){
        icon=i;
    }

    public BufferedImage getIcon() {
        return icon;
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

    public int getFinalX() {
        return finalX;
    }

    public void setFinalX(int finalX) {
        this.finalX = finalX;
    }

    public int getFinalY() {
        return finalY;
    }

    public void setFinalY(int finalY) {
        this.finalY = finalY;
    }

    public Point getPath(int x) {
        return path[x];
    }

    public void setPath(int pos, Point x) {
        path[pos] = x;
    }

    public int getCurrentPoint() {
        return currentPoint;
    }

    public void setCurrentPoint(int currentPoint) {
        this.currentPoint = currentPoint;
    }
}