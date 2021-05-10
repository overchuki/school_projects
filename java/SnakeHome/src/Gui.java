import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

public class Gui extends JFrame {

    private int snakeLength=1;

    private int squaresToFill=0;

    private int speed;

    private int xDir=0;
    private int yDir=0;

    private Square[][] board = new Square[30][60];
    private ArrayList<SnakePoint> snake = new ArrayList<>();

    private GameGraphics graphics;

    private Timer gameTimer;

    private String[] options = {"Easy","Medium","Hard"};

    public Gui(){
        int choice=JOptionPane.showOptionDialog(null,"Choose your Difficulty:","Choose one below",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE,null,options,"Easy");
        switch(choice){
            case 0:
                speed=8;
                break;
            case 1:
                speed=12;
                break;
            case 2:
                speed=16;
                break;
            case JOptionPane.CLOSED_OPTION:
                System.exit(0);
        }

        setTitle("Snake!");
        setSize(3007,1561);
        setLocationRelativeTo(null);
        setBackground(Color.BLACK);
        setResizable(false);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        graphics = new GameGraphics();
        add(graphics);

        graphics.repaint();

        resetGame();

        addKeyListener(new KeyListener() {
            public void keyTyped(KeyEvent e) {

            }
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == 38) {
                    //up arrow
                    if(snakeLength==1||snake.get(0).getyPos()-1!=snake.get(1).getyPos()) {
                        xDir = 0;
                        yDir = -1;
                    }
                } else if (e.getKeyCode() == 40) {
                    //down arrow
                    if(snakeLength==1||snake.get(0).getyPos()+1!=snake.get(1).getyPos()) {
                        xDir = 0;
                        yDir = 1;
                    }
                }

                if (e.getKeyCode() == 37) {
                    //left arrow
                    if(snakeLength==1||snake.get(0).getxPos()-1!=snake.get(1).getxPos()) {
                        yDir = 0;
                        xDir = -1;
                    }
                } else if (e.getKeyCode() == 39) {
                    //right arrow
                    if(snakeLength==1||snake.get(0).getxPos()+1!=snake.get(1).getxPos()) {
                        yDir = 0;
                        xDir = 1;
                    }
                }
            }
            public void keyReleased(KeyEvent e) {

            }
        });

        setVisible(true);
    }

    public void resetGame(){
        xDir=0;
        yDir=0;
        snakeLength=1;
        snake.clear();
        squaresToFill=0;

        gameTimer = new Timer("animation");

        for (int i = 0; i < 30; i++) {
            for (int j = 0; j < 60; j++) {
                board[i][j] = new Square();
                board[i][j].setStatus(-1);
            }
        }
        board[2][2].setStatus(0);

        setRandomFoodLocation();

        snake.add(new SnakePoint(2,2));

        gameTimer.scheduleAtFixedRate(new Task(),0,(1000/speed));
    }

    public void setRandomFoodLocation(){
        int x = 1+(int)(Math.random()*28);
        int y = 1+(int)(Math.random()*58);
        while(board[x][y].getStatus()==0){
            x = 1+(int)(Math.random()*28);
            y = 1+(int)(Math.random()*58);
        }
        board[x][y].setStatus(1);
    }

    private class GameGraphics extends Component {
        public void paint(Graphics g){
            Graphics2D g2 = (Graphics2D) g;

            g2.setColor(Color.BLACK);
            g2.fillRect(0,0,getWidth(),getHeight());

            for (int i = 0; i < 30; i++) {
                for (int j = 0; j < 60; j++) {
                    if(board[i][j].getStatus()==-1){
                        g2.setColor(Color.BLACK);
                    }else if(board[i][j].getStatus()==0){
                        g2.setColor(Color.WHITE);
                    }else if(board[i][j].getStatus()==1){
                        g2.setColor(Color.BLUE);
                    }
                    if((i==0||i==29)||(j==0||j==59)){
                        g2.setColor(Color.RED);
                    }
                    if(board[i][j].getStatus()==-2){
                        g2.setColor(Color.GRAY);
                    }

                    g2.fillRect((j * 50)+3, (i * 50)+3, 44, 44);
                }
            }

            g2.setColor(Color.WHITE);
            g2.setFont(new Font("Arial",Font.BOLD,60));
            g2.drawString(snakeLength+"",2830,150);
        }
    }

    public void endGame(){
        JOptionPane.showMessageDialog(null,"You Lose!");
        resetGame();
    }

    private class Task extends TimerTask{
        public void run() {
            graphics.repaint();

            int frontX = snake.get(0).getxPos();
            int frontY = snake.get(0).getyPos();

            int backX = snake.get(snakeLength-1).getxPos();
            int backY = snake.get(snakeLength-1).getyPos();

            if((frontX+xDir==0||frontX+xDir==59)||(frontY+yDir==0||frontY+yDir==29)){
                board[frontY+yDir][frontX+xDir].setStatus(-2);
                graphics.repaint();
                endGame();
                gameTimer.cancel();
            }

            for(int i = 2;i<snakeLength;i++){
                if(frontX+xDir==snake.get(i).getxPos()&&frontY+yDir==snake.get(i).getyPos()){
                    board[frontY+yDir][frontX+xDir].setStatus(-2);
                    graphics.repaint();
                    endGame();
                    gameTimer.cancel();
                }
            }

            if(board[frontY+yDir][frontX+xDir].getStatus()==1){
                squaresToFill+=3;
                setRandomFoodLocation();
            }

            if(squaresToFill>0){
                snake.add(new SnakePoint(backX-xDir,backY-yDir));
                snakeLength++;
                squaresToFill--;
            }

            for(int i = 1;i<29;i++){
                for(int j = 1;j<59;j++){
                    if(board[i][j].getStatus()!=1) {
                        board[i][j].setStatus(-1);
                    }
                }
            }

            for(int i = snakeLength-1;i>0;i--){
                snake.get(i).setxPos(snake.get(i-1).getxPos());
                snake.get(i).setyPos(snake.get(i-1).getyPos());
            }

            snake.get(0).setxPos(frontX+xDir);
            snake.get(0).setyPos(frontY+yDir);

            for(int i = 0;i<snakeLength;i++){
                board[snake.get(i).getyPos()][snake.get(i).getxPos()].setStatus(0);
            }
        }
    }
}