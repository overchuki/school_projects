public class GameRun {
    private static int playerNum;
    private static int turn = 1;
    private static int direction = 1;

    public GameRun(int p){
        playerNum=p;
    }

    public int getDirection(){
        return direction;
    }

    public int getPNum(){
        return playerNum;
    }

    public void changeDirection(){
        direction=direction*(-1);
    }

    public void nextTurn(){
        if(turn+direction<playerNum+1&&turn+direction>0){
            turn+=direction;
        }else if(turn+direction>playerNum){
            turn=1;
        }else if(turn+direction<1){
            turn=playerNum;
        }
    }

    public int nextPlayersTurn(int x){
        int nextTurn = 0;
        if(x+direction<playerNum+1&&x+direction>0){
            nextTurn=x+direction;
        }else if(x+direction>playerNum){
            nextTurn=1;
        }else if(x+direction<1){
            nextTurn=playerNum;
        }
        return nextTurn;
    }

    public int getTurn(){
        return turn;
    }
}