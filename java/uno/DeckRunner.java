public class DeckRunner {

    public static User[] players;
    public static Deck run = new Deck();

    public static void main(String[] args){
        run.shuffle();
        new Gui();
    }

    public User getPlayer(int x){
        return players[x];
    }

    public void shuffleDiscardPile(){
        run.shuffleDiscard();
    }

    public void handOutCards(int num){
        players = new User[num];
        for(int a = 0; a<num;++a){
            players[a]=new User();
        }
        for(int i = 0; i<7;i++){
            for(int j = 0; j<num; ++j){
                players[j].addCard(run.getCard());
            }
        }
    }
}