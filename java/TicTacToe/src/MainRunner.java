import jdk.nashorn.internal.scripts.JO;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainRunner extends JFrame {
    //0 is for X, 1 is for O

    private JButton[] buttons= new JButton[9];
    private boolean[] buttonsHit = new boolean[9];
    private Point[] points = new Point[9];
    private ImageIcon blank = new ImageIcon("src\\blankSquare.png");
    private ImageIcon x = new ImageIcon("src\\x.png");
    private ImageIcon o = new ImageIcon("src\\o.png");

    private static MainRunner game;

    private int squaresFilledIn=0;

    private int turn=0;

    public static void main(String[] args){
        game = new MainRunner();
    }

    public MainRunner(){
        setTitle("Tic Tac Toe");
        setLayout(new GridLayout(3,3));
        setSize(1026,1026);
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        for(int i = 0;i<9;i++){
            points[i]=new Point();
            buttons[i]=new JButton();
            buttons[i].setMargin(new Insets(0,0,0,0));
            buttons[i].setIcon(blank);
            buttons[i].addActionListener(new Handler());
            buttonsHit[i]=false;
            add(buttons[i]);
        }

        setVisible(true);
    }

    public void nextTurn(){
        if(turn==0){
            turn++;
        }else{
            turn--;
        }
    }

    public void resetGame(){
        game.setVisible(false);
        squaresFilledIn=0;
        turn=0;
        game = new MainRunner();
    }

    public void checkForWinner(int i){
        if((points[0].getStatus()==0&&points[3].getStatus()==0&&points[6].getStatus()==0)||
                (points[1].getStatus()==0&&points[4].getStatus()==0&&points[7].getStatus()==0)||
                (points[2].getStatus()==0&&points[5].getStatus()==0&&points[8].getStatus()==0)||
                (points[0].getStatus()==0&&points[1].getStatus()==0&&points[2].getStatus()==0)||
                (points[3].getStatus()==0&&points[4].getStatus()==0&&points[5].getStatus()==0)||
                (points[6].getStatus()==0&&points[7].getStatus()==0&&points[8].getStatus()==0)||
                (points[0].getStatus()==0&&points[4].getStatus()==0&&points[8].getStatus()==0)||
                (points[2].getStatus()==0&&points[4].getStatus()==0&&points[6].getStatus()==0)){
            JOptionPane.showMessageDialog(null,"X's win!");
            resetGame();
        }else if((points[0].getStatus()==1&&points[3].getStatus()==1&&points[6].getStatus()==1)||
                (points[1].getStatus()==1&&points[4].getStatus()==1&&points[7].getStatus()==1)||
                (points[2].getStatus()==1&&points[5].getStatus()==1&&points[8].getStatus()==1)||
                (points[0].getStatus()==1&&points[1].getStatus()==1&&points[2].getStatus()==1)||
                (points[3].getStatus()==1&&points[4].getStatus()==1&&points[5].getStatus()==1)||
                (points[6].getStatus()==1&&points[7].getStatus()==1&&points[8].getStatus()==1)||
                (points[0].getStatus()==1&&points[4].getStatus()==1&&points[8].getStatus()==1)||
                (points[2].getStatus()==1&&points[4].getStatus()==1&&points[6].getStatus()==1)){
            JOptionPane.showMessageDialog(null,"O's win!");
            resetGame();
        }else if(squaresFilledIn==9){
            JOptionPane.showMessageDialog(null,"It's a Tie");
            resetGame();
        }
    }

    private class Handler implements ActionListener{
        public void actionPerformed(ActionEvent e){
            for(int i = 0;i<9;i++){
                if(e.getSource()==buttons[i]){
                    if(turn==0&&!buttonsHit[i]){
                        squaresFilledIn++;
                        buttonsHit[i]=true;
                        points[i].setStatus(0);
                        buttons[i].setIcon(x);
                        buttons[i].removeActionListener(new Handler());
                        checkForWinner(0);
                        nextTurn();
                    }
                    if(turn==1&&!buttonsHit[i]){
                        squaresFilledIn++;
                        buttonsHit[i]=true;
                        points[i].setStatus(1);
                        buttons[i].setIcon(o);
                        buttons[i].removeActionListener(new Handler());
                        checkForWinner(1);
                        nextTurn();
                    }
                }
            }
        }
    }
}