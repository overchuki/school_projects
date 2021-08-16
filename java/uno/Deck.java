import java.util.ArrayList;

public class Deck {
    public static ArrayList<UnoCard> deck = new ArrayList<UnoCard>();
    public static ArrayList<UnoCard> discardPile = new ArrayList<UnoCard>();

    public void shuffle(){
        deck.clear();
        discardPile.clear();
        for(int i = 0; i<108; i++) {
            UnoCard curCard = new UnoCard();
            while (inDeck(i, curCard)) {
                curCard = new UnoCard();
            }
            deck.add(curCard);
        }
    }

    public void shuffleDiscard(){

    }

    public int getSize(){
        return deck.size();
    }

    public void addToDiscard(UnoCard i){
        discardPile.add(i);
    }

    public boolean inDeck(int spot, UnoCard card){
        for(int j = 0; j<spot; j++){
            if(card.toString().equals(deck.get(j).toString())){
                return true;
            }
        }
        return false;
    }

    public UnoCard getCard(){
        UnoCard i = deck.get(0);
        deck.remove(0);
        return i;
    }

    public UnoCard getCardNoRemove(){
        UnoCard a = deck.get(0);
        return a;
    }
}