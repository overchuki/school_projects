import java.util.*;

public class User {
    public ArrayList<UnoCard> hand = new ArrayList<>();

    public void addCard(UnoCard i){
        hand.add(i);
    }

    public int handSize(){
        return hand.size();
    }

    public UnoCard takeCard(int x){
        UnoCard i = hand.get(x);
        hand.remove(x);
        return i;
    }

    public UnoCard getCard(int x){
        return hand.get(x);
    }
}
