import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.*;
import java.util.Timer;

public class Gui extends JFrame {

    //all variables and arraylists for the characters
    private ArrayList<Ship> ships = new ArrayList<>();
    private ArrayList<Bullet> playerBullets = new ArrayList<>();
    private ArrayList<Bullet> enemyBullets = new ArrayList<>();
    private ArrayList<Star> stars = new ArrayList<>();

    //variables for future expansion
    private boolean sandBox=false,levelOne=false,levelTwo=false,levelThree=false,levelFour=false,levelFive=false,levelSix=false,levelSeven=false,levelEight,levelNine=false,levelTen=false;
    private boolean startScreen=true,levelSelectScreen=false,gameScreen=false,pauseScreen=false;

    private JPanel levelSelect;
    private JButton play,sandBoxB,levelOneB,levelTwoB,levelThreeB,levelFourB,levelFiveB,levelSixB,levelSevenB,levelEightB,levelNineB,levelTenB;

    private boolean gameOver = false;
    private boolean nextBullet = true;
    private BufferedImage player;
    private BufferedImage enemy;
    private BufferedImage bossEasy;

    private int waveTimer = 120;

    private int curWave = 0;

    private int BAR_WIDTH = 100;
    private int BAR_HEIGHT = 10;

    private GameGraphics graphics;

    private int frameWidth;
    private int frameHeight;

    private Graphics2D g2;

    private Timer timer;
    private Timer backgroundTimer;

    //constructor that creates the window
    public Gui(){
        setTitle("Star Fighter");
        setResizable(false);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(1500,1500);
        setLocationRelativeTo(null);

        //sets images up for each ship
        try {
            player = ImageIO.read(new File("Ships\\player.png"));
            enemy = ImageIO.read(new File("Ships\\enemy.png"));
            bossEasy = ImageIO.read(new File("Ships\\boss.png"));
        }catch (IOException e){
            System.out.println(e);
        }

        //sets up random stars above the screen
        for(int i = 0;i<40;i++){
            stars.add(new Star((int)(Math.random()*1500),(int)(Math.random()*getHeight()),10+(int)(Math.random()*30)));
            int color = stars.get(i).getMinColor()+(int)(Math.random()*(255-stars.get(i).getMinColor()));
            stars.get(i).setColor(new Color(color,color,color));
        }

        //sets up graphics and timers
        graphics=new GameGraphics();
        add(graphics);

        backgroundTimer = new Timer("background");
        backgroundTimer.scheduleAtFixedRate(new BackgroundTask(),0,1000/60);

        setGameScreen();

        //keylisteners for ship movements and shooting
        addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {
            }
            @Override
            public void keyPressed(KeyEvent e) {
                //space bar
                if(e.getKeyCode()==32&&nextBullet&&gameScreen){
                    Ship ship = ships.get(0);
                    graphics.shootBullet(ship.getxPos()+(ship.getWidth()/2),ship.getyPos()+(ship.getHeight()/2),0,-20);
                    nextBullet=false;
                }
                //up arrow
                if((e.getKeyCode()==38||e.getKeyCode()==87)&&gameScreen){
                    ships.get(0).setyDir(-10);
                }
                //down arrow
                if((e.getKeyCode()==40||e.getKeyCode()==83)&&gameScreen){
                    ships.get(0).setyDir(10);
                }
                //left arrow
                if((e.getKeyCode()==37||e.getKeyCode()==65)&&gameScreen){
                    ships.get(0).setxDir(-10);
                }
                //right arrow
                if((e.getKeyCode()==39||e.getKeyCode()==68)&&gameScreen){
                    ships.get(0).setxDir(10);
                }
            }
            @Override
            public void keyReleased(KeyEvent e) {
                //up arrow
                if(e.getKeyCode()==38||e.getKeyCode()==87){
                    ships.get(0).setyDir(0);
                }
                //down arrow
                if(e.getKeyCode()==40||e.getKeyCode()==83){
                    ships.get(0).setyDir(0);
                }
                //left arrow
                if(e.getKeyCode()==37||e.getKeyCode()==65){
                    ships.get(0).setxDir(0);
                }
                //right arrow
                if(e.getKeyCode()==39||e.getKeyCode()==68){
                    ships.get(0).setxDir(0);
                }
                //space bar
                if(e.getKeyCode()==32){
                    nextBullet=true;
                }
            }
        });

        setVisible(true);
    }

    //sets up the game start
    public void setGameScreen(){
        startScreen=false;
        gameScreen=true;

        ships.add(new Ship(740,1000,100,100,100,"player",0,0,0,0,1));

        timer = new Timer("animation");
        timer.scheduleAtFixedRate(new Task(),200,1000/60);
    }

    //graphics class
    private class GameGraphics extends Component{
        //explosion for future expansion
        public void exposion(Color color, int x, int y, int size){

        }

        //shoots bullet from given coords into given direction
        public void shootBullet(int x, int y, int xDir, int yDir){
            playerBullets.add(new Bullet(x,y,50,xDir,yDir,"player",10,50));
        }

        //enemy bullets are shot same as above
        public void shootEnemyBullet(int x, int y, int xDir, int yDir,int d, String t,int w, int h){
            enemyBullets.add(new Bullet(x,y,d,xDir,yDir,t,w,h));
        }

        //draws the stars in the background
        public void drawStars(){
            g2.setColor(Color.BLACK);
            g2.fillRect(0,0,getWidth(),getHeight());

            for(int i = 0;i<stars.size();i++){
                Star star = stars.get(i);
                g2.setColor(star.getColor());
                g2.fillArc(star.getX(),star.getY(),star.getSize(),star.getSize(),0,360);
            }
        }

        //paint method
        public void paint(Graphics g){
            g2 = (Graphics2D) g;

            drawStars();

            //if the player has lost, game over screen shows
            if(gameOver){
                g2.setColor(Color.BLACK);
                g2.fillRect(0,0,frameWidth,frameHeight);
                g2.setColor(Color.WHITE);
                g2.setFont(new Font("Arial",Font.BOLD,70));
                g2.drawString("Game Over!",(frameWidth/2)-200,(frameHeight/2)-50);
                g2.drawString("You Reached Wave "+curWave,(frameWidth/2)-330,(frameHeight/2)+50);
            }else {
                //else prints out all bullets, enemy ships, and friendly ship
                frameWidth = getWidth();
                frameHeight = getHeight();

                for (int i = 0; i < playerBullets.size(); i++) {
                    Bullet bullet = playerBullets.get(i);
                    g2.setColor(Color.RED);
                    g2.fillRect(bullet.getxPos(), bullet.getyPos(), 10, 50);
                }

                for (int i = 0; i < enemyBullets.size(); i++) {
                    Bullet bullet = enemyBullets.get(i);
                    g2.setColor(Color.BLUE);
                    if (bullet.getType().equals("basicEnemy")) {
                        g2.fillRect(bullet.getxPos(), bullet.getyPos(), bullet.getWidth(), bullet.getHeight());
                    } else if (bullet.getType().equals("circle")) {
                        g2.fillArc(bullet.getxPos(), bullet.getyPos(), bullet.getWidth(), bullet.getHeight(), 0, 360);
                    }
                }

                for (int i = 0; i < ships.size(); i++) {
                    Ship curShip = ships.get(i);
                    if (curShip.getHealth() > 0) {
                        if (i == 0) {
                            g2.drawImage(player, curShip.getxPos(), curShip.getyPos(), 100, 100, null);
                        } else if (curShip.getType().equals("basic")) {
                            g2.drawImage(enemy, curShip.getxPos(), curShip.getyPos(), 100, 50, null);

                            //draws path if I need
//                            g2.fillRect(curShip.getPath(0).getX(),curShip.getPath(0).getY(),10,10);
//                            g2.drawLine(curShip.getPath(0).getX(),curShip.getPath(0).getY(),curShip.getPath(1).getX(),curShip.getPath(1).getY());
//
//                            g2.fillRect(curShip.getPath(1).getX(),curShip.getPath(1).getY(),10,10);
//                            g2.drawLine(curShip.getPath(1).getX(),curShip.getPath(1).getY(),curShip.getPath(2).getX(),curShip.getPath(2).getY());
//
//                            g2.fillRect(curShip.getPath(2).getX(),curShip.getPath(2).getY(),10,10);
//                            g2.drawLine(curShip.getPath(2).getX(),curShip.getPath(2).getY(),curShip.getPath(3).getX(),curShip.getPath(3).getY());
//
//                            g2.fillRect(curShip.getPath(3).getX(),curShip.getPath(3).getY(),10,10);
//                            g2.drawLine(curShip.getPath(3).getX(),curShip.getPath(3).getY(),curShip.getPath(4).getX(),curShip.getPath(4).getY());
//
//                            g2.fillRect(curShip.getPath(4).getX(),curShip.getPath(4).getY(),10,10);
                        } else if (curShip.getType().equals("bossEasy")) {
                            g2.drawImage(bossEasy, curShip.getxPos(), curShip.getyPos(), 500, 500, null);
                        }
                        g2.setColor(Color.red);
                        g2.fillRect(curShip.getxPos() + ((curShip.getWidth() / 2) - (BAR_WIDTH / 2)), curShip.getyPos() + (curShip.getHeight() + 15), BAR_WIDTH, BAR_HEIGHT);
                        g2.setColor(Color.green);
                        g2.fillRect(curShip.getxPos() + ((curShip.getWidth() / 2) - (BAR_WIDTH / 2)), curShip.getyPos() + (curShip.getHeight() + 15), (int) (((curShip.getHealth() * 1.0) / curShip.getInitialHealth()) * 100), BAR_HEIGHT);
                    } else {
                        exposion(Color.RED, curShip.getxPos() + (curShip.getWidth() / 2), curShip.getyPos() + (curShip.getHeight() / 2), 1);
                        if (i == 0) {
                            gameOver();
                            break;
                        }
                        ships.remove(i);
                    }
                }

                //shows wave number on screen when prompted
                if(gameScreen) {
                    g2.setColor(Color.WHITE);
                    g2.setFont(new Font("Ariel", Font.BOLD, 60));
                    g2.drawString(curWave + "", getWidth() - 100, 100);
                    if (waveTimer > 0) {
                        waveTimer--;
                        g2.drawString("Wave " + curWave, (getWidth() / 2) - 70, (getHeight() / 2) - 20);
                    }
                }
            }
        }
    }

    //background task for the stars in the background
    private class BackgroundTask extends TimerTask{
        public void run(){
            graphics.repaint();
            //changes the location of the stars based on size
            for(int i = 0;i<stars.size();i++){
                Star star = stars.get(i);
                star.setY(star.getY()+star.getyDir());
                if(star.getY()>frameHeight+10){
                    stars.remove(i);
                    stars.add(new Star((int)(Math.random()*1500),-(int)(Math.random()*getHeight()),10+(int)(Math.random()*30)));
                    int color = stars.get(stars.size()-1).getMinColor()+(int)(Math.random()*(245-stars.get(stars.size()-1).getMinColor()));
                    stars.get(stars.size()-1).setColor(new Color(color,color,color));
                }
            }
        }
    }

    //game over screen prompted
    public void gameOver(){
        timer.cancel();
        gameOver=true;
        graphics.repaint();
    }

    //creates points used in the path
    private Point pointOne=new Point(0,0);
    private Point pointTwo=new Point(0,0);
    private Point pointThree=new Point(0,0);

    //creates a row of basic enemies on the screen based on wave
    public void drawRowOfBasicShips(int x,int i){
        if(i%2==0) {
            for (int j = 0; j < 5; j++) {
                ships.add(new Ship(x + ((j * 200) + 300), (i * 100) + 900, 100, 100, 50, "basic", ((j * 200) + 300), (1 + i) * 100, 0, -20, 5));
                if (j == 0) {
                    ships.get(ships.size() - 1).setPointsBasicRight();
                    pointOne = ships.get(ships.size() - 1).getPath(1);
                    pointTwo = ships.get(ships.size() - 1).getPath(2);
                    pointThree = ships.get(ships.size() - 1).getPath(3);
                } else {
                    ships.get(ships.size() - 1).setPointsOffLeaderBasic(pointOne, pointTwo, pointThree);
                }
            }
        }else{
            for (int j = 4; j >= 0; j--) {
                ships.add(new Ship(((j * 200) + 300)-x, (i * 100) + 900, 100, 100, 50, "basic", ((j * 200) + 300), (1 + i) * 100, 0, 20, 5));
                if (j == 4) {
                    ships.get(ships.size() - 1).setPointsBasicLeft();
                    pointOne = ships.get(ships.size() - 1).getPath(1);
                    pointTwo = ships.get(ships.size() - 1).getPath(2);
                    pointThree = ships.get(ships.size() - 1).getPath(3);
                } else {
                    ships.get(ships.size() - 1).setPointsOffLeaderBasic(pointOne, pointTwo, pointThree);
                }
            }
        }
    }

    //starts a basic wave with either basic ships or a boss
    public void startWave(int x){
        waveTimer=120;
        if(x%5!=0) {
            for (int i = 0; i < x; i++) {
                drawRowOfBasicShips(1500*(i+1),i);
            }
        }else{
            ships.add(new Ship(500,-600,5000,500,500,"bossEasy",500,100,4,0,5));
            ships.get(ships.size()-1).setPointsBossEasy();
        }
    }

    //might implement levels later, for now empty
    public void playLevelOne(){

    }

    public void playLevelTwo(){

    }

    public void playLevelThree(){

    }

    public void playLevelFour(){

    }

    public void playLevelFive(){

    }

    public void playLevelSix(){

    }

    public void playLevelSeven(){

    }

    public void playLevelEight(){

    }

    public void playLevelNine(){

    }

    public void playLevelTen(){

    }

    //main task
    private class Task extends TimerTask{

        //changes direction and position of the ships
        public void regulateBasicEnemies(Ship curShip) {
            if (curShip.getxPos() == curShip.getPath(curShip.getCurrentPoint()).getX() && curShip.getyPos() == curShip.getPath(curShip.getCurrentPoint()).getY()&&curShip.getCurrentPoint()<4) {
                curShip.setCurrentPoint(curShip.getCurrentPoint()+1);
                curShip.setxDir((curShip.getPath(curShip.getCurrentPoint()).distanceToX(curShip.getxPos()) / 100)*4);
                curShip.setyDir((curShip.getPath(curShip.getCurrentPoint()).distanceToY(curShip.getyPos()) / 100)*4);
            }else if(curShip.getxPos() == curShip.getPath(curShip.getCurrentPoint()).getX() && curShip.getyPos() == curShip.getPath(curShip.getCurrentPoint()).getY()&&curShip.getCurrentPoint()==4){
                curShip.setxDir(0);
                curShip.setyDir(0);
            }

            curShip.setxPos(curShip.getxPos()+curShip.getxDir());
            curShip.setyPos(curShip.getyPos()+curShip.getyDir());
        }

        //changes position and direction of boss
        public void regulateBossEasy(Ship curShip){
            if (curShip.getxPos() == curShip.getPath(curShip.getCurrentPoint()).getX() && curShip.getyPos() == curShip.getPath(curShip.getCurrentPoint()).getY()&&curShip.getCurrentPoint()<4) {
                curShip.setCurrentPoint(curShip.getCurrentPoint()+1);
                curShip.setxDir(curShip.getPath(curShip.getCurrentPoint()).distanceToX(curShip.getxPos()) / 100);
                curShip.setyDir(curShip.getPath(curShip.getCurrentPoint()).distanceToY(curShip.getyPos()) / 100);
            }else if(curShip.getxPos() == curShip.getPath(curShip.getCurrentPoint()).getX() && curShip.getyPos() == curShip.getPath(curShip.getCurrentPoint()).getY()&&curShip.getCurrentPoint()==4){
                curShip.setCurrentPoint(1);
                curShip.setxDir(curShip.getPath(curShip.getCurrentPoint()).distanceToX(curShip.getxPos()) / 100);
                curShip.setyDir(curShip.getPath(curShip.getCurrentPoint()).distanceToY(curShip.getyPos()) / 100);
            }

            curShip.setxPos(curShip.getxPos()+curShip.getxDir());
            curShip.setyPos(curShip.getyPos()+curShip.getyDir());
        }

        //changes the position of every ship
        public void chageShipPos(){
            for(int i = 1;i<ships.size();i++){
                Ship curShip = ships.get(i);
                if(curShip.getType().equals("basic")) {
                    regulateBasicEnemies(curShip);
                }else if(curShip.getType().equals("bossEasy")){
                    regulateBossEasy(curShip);
                }
            }
        }

        //changes the position of the bullets based off of direction
        public void changeBulletPos(ArrayList<Bullet> arrayList){
            for(int i = 0;i<arrayList.size();i++){
                arrayList.get(i).setxPos(arrayList.get(i).getxPos()+arrayList.get(i).getxDir());
                arrayList.get(i).setyPos(arrayList.get(i).getyPos()+arrayList.get(i).getyDir());
                if((arrayList.get(i).getxPos()>frameWidth||arrayList.get(i).getxPos()+10<0)||(arrayList.get(i).getyPos()+50<0||arrayList.get(i).getyPos()>frameHeight)){
                    arrayList.remove(i);
                }
            }
        }

        //changes the position of the player ship
        public void regulateMainShip(){
            Ship ship = ships.get(0);
            if((ship.getxPos()+ship.getWidth()<=frameWidth||ship.getxDir()==-10)&&(ship.getxPos()>=0||ship.getxDir()==10)) {
                ship.setxPos(ship.getxPos() + ship.getxDir());
            }
            if((ship.getyPos()+ship.getHeight()<=frameHeight||ship.getyDir()==-10)&&(ship.getyPos()>=0||ship.getyDir()==10)) {
                ship.setyPos(ship.getyPos() + ship.getyDir());
            }
        }

        //checks if any player bullets have hit the ships
        public void checkForHitsOnEnemy(){
            for(int i = 1;i<ships.size();i++){
                int topOfShip = ships.get(i).getyPos();
                int bottomOfShip = ships.get(i).getyPos()+ships.get(i).getHeight();
                int leftOfShip = ships.get(i).getxPos();
                int rightOfShip = ships.get(i).getxPos()+ships.get(i).getWidth();
                for(int j = 0;j<playerBullets.size();j++){
                    int topOfBullet = playerBullets.get(j).getyPos();
                    int leftOfBullet = playerBullets.get(j).getxPos();
                    int rightOfBullet = playerBullets.get(j).getxPos()+10;
                    if((leftOfBullet<=rightOfShip&&rightOfBullet>=leftOfShip)&&(topOfBullet<=bottomOfShip&&topOfBullet>=topOfShip)){
                        ships.get(i).setHealth(ships.get(i).getHealth()-playerBullets.get(j).getDamage());
                        playerBullets.remove(j);
                    }
                }
            }
        }

        //checks if any emeny bullets have hit the player
        public void checkForHitsOnPlayer(){
            Ship player = ships.get(0);
            int topOfShip = player.getyPos();
            int bottomOfShip = player.getyPos()+player.getHeight();
            int leftOfShip = player.getxPos();
            int rightOfShip = player.getxPos()+player.getWidth();
            for(int i = 0;i<enemyBullets.size();i++){
                Bullet bullet = enemyBullets.get(i);
                int bottomOfBullet = bullet.getyPos()+50;
                int leftOfBullet = bullet.getxPos();
                int rightOfBullet = bullet.getxPos()+10;
                if((leftOfBullet<=rightOfShip&&rightOfBullet>=leftOfShip)&&(bottomOfBullet>=topOfShip&&bottomOfBullet<=bottomOfShip)){
                    player.setHealth(player.getHealth()-bullet.getDamage());
                    enemyBullets.remove(i);
                }
            }
        }

        //shoots enemy bullets based on timer
        public void shootEnemyBullets(){
            for(int i = 1;i<ships.size();i++){
                Ship curShip = ships.get(i);
                if(ships.get(i).getType().equals("basic")&&curShip.getBulletTimer()==0) {
                    graphics.shootEnemyBullet(ships.get(i).getxPos() + (ships.get(i).getWidth() / 2), ships.get(i).getyPos() + ships.get(i).getHeight(), 0, 5,30,"basicEnemy",10,50);
                    curShip.setRandomBulletTimer(150,210);
                }else if(ships.get(i).getType().equals("bossEasy")&&curShip.getBulletTimer()==0){
                    graphics.shootEnemyBullet(ships.get(i).getxPos() + (ships.get(i).getWidth()/2)+150, ships.get(i).getyPos() + ships.get(i).getHeight(), 5, 5,50,"circle",50,50);
                    graphics.shootEnemyBullet(ships.get(i).getxPos() + (ships.get(i).getWidth()/2)-200, ships.get(i).getyPos() + ships.get(i).getHeight(), -5, 5,50,"circle",50,50);
                    graphics.shootEnemyBullet(ships.get(i).getxPos() + (ships.get(i).getWidth() / 2), ships.get(i).getyPos() + ships.get(i).getHeight(), 0, 5,50,"circle",50,50);
                    curShip.setRandomBulletTimer(45,55);
                }else{
                    curShip.lowerBulletTimer();
                }
            }
        }

        //unfinished method that checks if any ships have collided with the player
        public void checkForShipCollisions(){
            Ship player = ships.get(0);
            int topOfPlayer = player.getyPos();
            int bottomOfPlayer = player.getyPos()+player.getHeight();
            int leftOfPlayer = player.getxPos();
            int rightOfPlayer = player.getxPos()+player.getWidth();
            //for(int i = )
        }

        //run method
        public void run(){
            //if player is alone, start new wave and regen health if needed
            if(ships.size()==1){
                curWave++;
                if(ships.get(0).getHealth()<100) {
                    ships.get(0).setHealth(ships.get(0).getHealth() + 10);
                }
                startWave(curWave);
            }

            //runs all the methods above to manipulate the game every frame
            regulateMainShip();
            chageShipPos();
            changeBulletPos(playerBullets);
            changeBulletPos(enemyBullets);

            shootEnemyBullets();

            checkForHitsOnEnemy();
            checkForHitsOnPlayer();
        }
    }
}