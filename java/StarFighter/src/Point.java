public class Point {

    private int x;
    private int y;

    //point class that stores the points in the path
    public Point(int xP, int yP){
        x=xP;
        y=yP;
    }

    public int distanceToX(int xPos){
        return x-xPos;
    }

    public int distanceToY(int yPos){
        return y-yPos;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }
}
