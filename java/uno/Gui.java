import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;


public class Gui extends JFrame {

    public String[] buttons = {"Red","Blue","Green","Yellow"};

    public JLabel title, discard;
    public JButton start, twoPlayer, threePlayer, fourPlayer, drawCard;
    public Font f = new Font("Ariel",Font.BOLD,25);
    public JPanel topLeft,top,topRight,midLeft,mid,midRight,bottomLeft,bottom,bottomRight;

    public String curColor;
    public String curNum;

    public DeckRunner run = new DeckRunner();
    public GameRun game;
    public Deck deck = new Deck();

    public ArrayList<JButton> pOneDeck = new ArrayList<JButton>();
    public ArrayList<JButton> pTwoDeck = new ArrayList<JButton>();
    public ArrayList<JButton> pThreeDeck = new ArrayList<JButton>();
    public ArrayList<JButton> pFourDeck = new ArrayList<JButton>();

    public GridBagConstraints gbc = new GridBagConstraints();

    public Gui(){
        super("Welcome to Uno");
        setLayout(new GridLayout(3,3));
        setSize(1080,720);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setBackground(Color.white);
        setLocationRelativeTo(null);

        topLeft = new JPanel();
        top = new JPanel();
        topRight = new JPanel();
        midLeft = new JPanel();
        mid = new JPanel();
        midRight = new JPanel();
        bottomLeft = new JPanel();
        bottom = new JPanel();
        bottomRight = new JPanel();

        top.setLayout(new FlowLayout());
        mid.setLayout(new GridBagLayout());
        midLeft.setLayout(new FlowLayout());
        midRight.setLayout(new FlowLayout());
        bottom.setLayout(new FlowLayout());

        title = new JLabel("Welcome to Uno");
        title.setFont(f);

        discard = new JLabel();
        discard.setFont(f);

        start = new JButton("Start");
        start.setFont(f);
        start.setBackground(Color.cyan);

        twoPlayer = new JButton("2 Players");
        twoPlayer.setFont(f);
        twoPlayer.setBackground(Color.MAGENTA);

        drawCard = new JButton();

        threePlayer = new JButton("3 Players");
        threePlayer.setFont(f);
        threePlayer.setBackground(Color.MAGENTA);

        fourPlayer = new JButton("4 Players");
        fourPlayer.setFont(f);
        fourPlayer.setBackground(Color.MAGENTA);

        add(topLeft);
        add(top);
        add(topRight);
        add(midLeft);
        add(mid);
        add(midRight);
        add(bottomLeft);
        add(bottom);
        add(bottomRight);

        start.addActionListener(new Handler());

        welcomeScreen();

        setVisible(true);
    }

    public void welcomeScreen(){
        twoPlayer.setVisible(false);
        threePlayer.setVisible(false);
        fourPlayer.setVisible(false);
        discard.setVisible(false);

        title.setText("Welcome to Uno");

        gbc.gridx=0;
        gbc.gridy=0;
        gbc.gridwidth=2;
        gbc.fill=GridBagConstraints.HORIZONTAL;
        mid.add(title);

        gbc.gridx=0;
        gbc.gridy=1;
        mid.add(start,gbc);
        start.setVisible(true);
    }

    public void choosePlayers(){
        start.setVisible(false);
        discard.setVisible(false);

        title.setText("Select number of Players:");
        title.setFont(new Font("Ariel",Font.PLAIN,20));

        gbc.gridx=0;
        gbc.gridy=1;
        mid.add(twoPlayer,gbc);

        gbc.gridx=0;
        gbc.gridy=2;
        mid.add(threePlayer,gbc);

        gbc.gridx=0;
        gbc.gridy=3;
        mid.add(fourPlayer,gbc);

        twoPlayer.setVisible(true);
        threePlayer.setVisible(true);
        fourPlayer.setVisible(true);
    }

    public void gameScreen(int pNum){
        start.setVisible(false);
        twoPlayer.setVisible(false);
        threePlayer.setVisible(false);
        fourPlayer.setVisible(false);
        title.setVisible(false);

        title.setText("");
        drawCard.setIcon(new ImageIcon("src\\UnoCards\\back.png"));
        drawCard.setMargin(new Insets(0,0,0,0));
        drawCard.setBorder(null);
        drawCard.addActionListener(new drawHandler());
        mid.add(drawCard);

        while(deck.getCardNoRemove().getName().equals("PlusFour")||deck.getCardNoRemove().getName().equals("Wild")){
            deck.getCard();
        }
        curColor=deck.getCardNoRemove().getColor().substring(0,deck.getCardNoRemove().getColor().length()-1);
        curNum=deck.getCardNoRemove().getName();
        discard.setIcon(deck.getCard().getImage());

        gbc.gridx=1;
        gbc.gridy=0;
        mid.add(discard,gbc);
        discard.setVisible(true);
    }

    public void setUpCards(int p){
        for(int i = 0; i<pOneDeck.size();i++){
            top.remove(pOneDeck.get(i));
        }
        pOneDeck.clear();

        for(int i = 0; i<pTwoDeck.size();i++){
            midRight.remove(pTwoDeck.get(i));
        }
        pTwoDeck.clear();

        for(int i = 0; i<pThreeDeck.size();i++){
            bottom.remove(pThreeDeck.get(i));
        }
        pThreeDeck.clear();

        for(int i = 0; i<pFourDeck.size();i++){
            midLeft.remove(pFourDeck.get(i));
        }
        pFourDeck.clear();

        for(int i =0; i<run.getPlayer(0).handSize();i++){
            pOneDeck.add(new JButton(run.getPlayer(0).getCard(i).getImage()));
            pOneDeck.get(i).setMargin(new Insets(0,0,0,0));
            pOneDeck.get(i).setBorder(null);
            pOneDeck.get(i).addActionListener(new OneHandler());
            top.add(pOneDeck.get(i));
        }
        for(int i =0; i<run.getPlayer(1).handSize();i++){
            pTwoDeck.add(new JButton(run.getPlayer(1).getCard(i).getImage()));
            pTwoDeck.get(i).setMargin(new Insets(0,0,0,0));
            pTwoDeck.get(i).setBorder(null);
            pTwoDeck.get(i).addActionListener(new TwoHandler());
            midRight.add(pTwoDeck.get(i));
        }
        if(p==3||p==4){
            for(int i =0; i<run.getPlayer(2).handSize();i++){
                pThreeDeck.add(new JButton(run.getPlayer(2).getCard(i).getImage()));
                pThreeDeck.get(i).setMargin(new Insets(0,0,0,0));
                pThreeDeck.get(i).setBorder(null);
                pThreeDeck.get(i).addActionListener(new ThreeHandler());
                bottom.add(pThreeDeck.get(i));
            }
            if(p==4){
                for(int i =0; i<run.getPlayer(3).handSize();i++){
                    pFourDeck.add(new JButton(run.getPlayer(3).getCard(i).getImage()));
                    pFourDeck.get(i).setMargin(new Insets(0,0,0,0));
                    pFourDeck.get(i).setBorder(null);
                    pFourDeck.get(i).addActionListener(new FourHandler());
                    midLeft.add(pFourDeck.get(i));
                }
            }
        }
    }

    public void oneActive(){
        for(int i = 0; i<run.getPlayer(0).handSize();i++){
            pOneDeck.get(i).setIcon(run.getPlayer(0).getCard(i).getImage());
        }
        twoNotActive();
        if(game.getPNum()==3||game.getPNum()==4) {
            threeNotActive();
            if(game.getPNum()==4) {
                fourNotActive();
            }
        }
    }

    public void oneNotActive(){
        for(int i = 0; i<run.getPlayer(0).handSize();i++){
            pOneDeck.get(i).setIcon(new ImageIcon("src\\UnoCards\\back.png"));
        }
    }

    public void twoActive(){
        for(int i = 0; i<run.getPlayer(1).handSize();i++){
            pTwoDeck.get(i).setIcon(run.getPlayer(1).getCard(i).getImage());
        }
        oneNotActive();
        if(game.getPNum()==3||game.getPNum()==4) {
            threeNotActive();
            if(game.getPNum()==4) {
                fourNotActive();
            }
        }
    }

    public void twoNotActive(){
        for(int i = 0; i<run.getPlayer(1).handSize();i++){
            pTwoDeck.get(i).setIcon(new ImageIcon("src\\UnoCards\\back.png"));
        }
    }

    public void threeActive(){
        for(int i = 0; i<run.getPlayer(2).handSize();i++){
            pThreeDeck.get(i).setIcon(run.getPlayer(2).getCard(i).getImage());
        }
        oneNotActive();
        twoNotActive();
        if(game.getPNum()==4){
            fourNotActive();
        }
    }

    public void threeNotActive(){
        for(int i = 0; i<run.getPlayer(2).handSize();i++){
            pThreeDeck.get(i).setIcon(new ImageIcon("src\\UnoCards\\back.png"));
        }
    }

    public void fourActive(){
        for(int i = 0; i<run.getPlayer(3).handSize();i++){
            pFourDeck.get(i).setIcon(run.getPlayer(3).getCard(i).getImage());
        }
        oneNotActive();
        twoNotActive();
        threeNotActive();
    }

    public void fourNotActive(){
        for(int i = 0; i<run.getPlayer(3).handSize();i++){
            pFourDeck.get(i).setIcon(new ImageIcon("src\\UnoCards\\back.png"));
        }
    }

    public void setActivePlayer(){
        if(game.getTurn()==1){
            oneActive();
        }
        if(game.getTurn()==2){
            twoActive();
        }
        if(game.getTurn()==3){
            threeActive();
        }
        if(game.getTurn()==4){
            fourActive();
        }
    }

    public void checkCard(int currPlayer, ActionEvent e){
        boolean skipTurn = false;
        UnoCard cardClicked;
        if(currPlayer==0) {
            cardClicked = run.getPlayer(currPlayer).getCard(pOneDeck.indexOf(e.getSource()));
        }else if(currPlayer==1) {
            cardClicked = run.getPlayer(currPlayer).getCard(pTwoDeck.indexOf(e.getSource()));
        }else if(currPlayer==2) {
            cardClicked = run.getPlayer(currPlayer).getCard(pThreeDeck.indexOf(e.getSource()));
        }else{
            cardClicked = run.getPlayer(currPlayer).getCard(pFourDeck.indexOf(e.getSource()));
        }

        if(cardClicked.getColor().substring(0,cardClicked.getColor().length()-1).equals(curColor)||cardClicked.getName().equals(curNum)||cardClicked.getName().equals("Wild")||cardClicked.getName().equals("PlusFour")) {
            discard.setIcon(cardClicked.getImage());

            curColor = cardClicked.getColor().substring(0, cardClicked.getColor().length() - 1);
            curNum = cardClicked.getName();

            if (cardClicked.getName().equals("Wild") || cardClicked.getName().equals("PlusFour")) {
                int color = JOptionPane.showOptionDialog(null, "Which color do you want to select?", "Choose Color",
                        JOptionPane.DEFAULT_OPTION, 0, new ImageIcon("src\\UnoCards\\questionIcon.png"), buttons, buttons);
                switch (color) {
                    case 0:
                        curColor = "Red";
                        curNum = null;
                        break;
                    case 1:
                        curColor = "Blue";
                        curNum = null;
                        break;
                    case 2:
                        curColor = "Green";
                        curNum = null;
                        break;
                    case 3:
                        curColor = "Yellow";
                        curNum = null;
                        break;
                }
                if (cardClicked.getName().equals("PlusFour")) {
                    run.getPlayer(game.nextPlayersTurn(currPlayer+1)-1).addCard(deck.getCard());
                    run.getPlayer(game.nextPlayersTurn(currPlayer+1)-1).addCard(deck.getCard());
                    run.getPlayer(game.nextPlayersTurn(currPlayer+1)-1).addCard(deck.getCard());
                    run.getPlayer(game.nextPlayersTurn(currPlayer+1)-1).addCard(deck.getCard());
                    skipTurn=true;
                }
            }

            if(cardClicked.getName().equals("Skip")){
                skipTurn=true;
            }

            if(cardClicked.getName().equals("Reverse")){
                game.changeDirection();
            }

            if(cardClicked.getName().equals("PlusTwo")){
                run.getPlayer(game.nextPlayersTurn(currPlayer+1)-1).addCard(deck.getCard());
                run.getPlayer(game.nextPlayersTurn(currPlayer+1)-1).addCard(deck.getCard());
            }

            if(currPlayer==0) {
                deck.addToDiscard(run.getPlayer(currPlayer).takeCard(pOneDeck.indexOf(e.getSource())));
            }else if(currPlayer==1) {
                deck.addToDiscard(run.getPlayer(currPlayer).takeCard(pTwoDeck.indexOf(e.getSource())));
            }else if(currPlayer==2) {
                deck.addToDiscard(run.getPlayer(currPlayer).takeCard(pThreeDeck.indexOf(e.getSource())));
            }else{
                deck.addToDiscard(run.getPlayer(currPlayer).takeCard(pFourDeck.indexOf(e.getSource())));
            }

            if(run.getPlayer(currPlayer).handSize()==0){
                top.setVisible(false);
                midLeft.setVisible(false);
                midRight.setVisible(false);
                bottom.setVisible(false);
                drawCard.setVisible(false);
                discard.setVisible(false);
                title.setVisible(true);
                title.setFont(new Font("Ariel",Font.BOLD,30));
                title.setText("Player "+(currPlayer+1)+" Wins!!!");
            }else {
                setUpCards(game.getPNum());
                setActivePlayer();
                for (int i = 0; i < run.getPlayer(currPlayer).handSize(); i++) {
                    System.out.println(run.getPlayer(currPlayer).handSize());
                    if (currPlayer == 0) {
                        pOneDeck.get(i).setIcon(new ImageIcon("src\\UnoCards\\back.png"));
                    }
                    if (currPlayer == 1) {
                        pTwoDeck.get(i).setIcon(new ImageIcon("src\\UnoCards\\back.png"));
                    }
                    if (currPlayer == 2) {
                        pThreeDeck.get(i).setIcon(new ImageIcon("src\\UnoCards\\back.png"));
                    }
                    if (currPlayer == 3) {
                        pFourDeck.get(i).setIcon(new ImageIcon("src\\UnoCards\\back.png"));
                    }
                }
                repaint();
                game.nextTurn();
                if(skipTurn){
                    game.nextTurn();
                }
                JOptionPane.showMessageDialog(null, "It is now player " + (game.getTurn()) + "'s turn,\ncontinue when the next player is here.");
                setUpCards(game.getPNum());
                setActivePlayer();
                repaint();
            }
        }else{
            JOptionPane.showMessageDialog(null,"That is not a valid card!\nYou can click on the deck to take a card.");
        }
    }

    private class drawHandler implements ActionListener{
        public void actionPerformed(ActionEvent e){
            UnoCard firstCard = deck.getCard();
            run.getPlayer(game.getTurn()-1).addCard(firstCard);
            if((!firstCard.getName().equals(curNum)&&!firstCard.getColor().substring(0,firstCard.getColor().length()-1).equals(curColor))&&(!firstCard.getName().equals("PlusFour")&&!firstCard.getName().equals("Wild"))) {
                JOptionPane.showMessageDialog(null,"You got a "+firstCard.getColor().substring(0,firstCard.getColor().length()-1)+" "+firstCard.getName()+"\nand cannot play it right now.");
                game.nextTurn();
            }
            if(deck.getSize()==0){
                discard.setVisible(false);
                JOptionPane.showMessageDialog(null,"There are no more cards in the deck,\nso the discard pile will be shuffled.");
                deck.shuffleDiscard();
                discard.setVisible(true);
            }
            setUpCards(game.getPNum());
            setActivePlayer();
            repaint();
        }
    }

    private class OneHandler implements ActionListener{
        public void actionPerformed(ActionEvent e){
            if(game.getTurn()==1){
                checkCard(0,e);
            }
        }
    }

    private class TwoHandler implements ActionListener{
        public void actionPerformed(ActionEvent e){
            if(game.getTurn()==2){
                checkCard(1,e);
            }
        }
    }

    private class ThreeHandler implements ActionListener{
        public void actionPerformed(ActionEvent e){
            if(game.getTurn()==3){
                checkCard(2,e);
            }
        }
    }

    private class FourHandler implements ActionListener{
        public void actionPerformed(ActionEvent e){
            if(game.getTurn()==4){
                checkCard(3,e);
            }
        }
    }

    private class Handler implements ActionListener{
        public void actionPerformed(ActionEvent e) {
            if(e.getSource()==start){
                choosePlayers();
                twoPlayer.addActionListener(new Handler());
                threePlayer.addActionListener(new Handler());
                fourPlayer.addActionListener(new Handler());
            }

            if(e.getSource()==twoPlayer){
                run.handOutCards(2);
                gameScreen(2);
                game=new GameRun(2);
                setUpCards(2);
                oneActive();
            }
            if(e.getSource()==threePlayer){
                run.handOutCards(3);
                gameScreen(3);
                game=new GameRun(3);
                setUpCards(3);
                oneActive();
            }
            if(e.getSource()==fourPlayer){
                run.handOutCards(4);
                gameScreen(4);
                game=new GameRun(4);
                setUpCards(4);
                oneActive();
            }
        }
    }
}