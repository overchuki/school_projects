package gamePackage;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;

import javafx.application.*;
import javafx.event.*;
import javafx.geometry.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.paint.*;
import javafx.scene.text.*;
import javafx.stage.*;
 
public class MainFX extends Application {
    
	//constants for font and size
	private final int SCREEN_WIDTH = 780;
	private final int SCREEN_HEIGHT = 450;
	private final int TITLE_FONT_SIZE = 20;
	private final int SECONDARY_FONT_SIZE = 13;
	private final int SCORE_FONT_SIZE = 15;
	
	//array of filepaths gives easy access when switching images, arraylist that stores each turn of the game for game logs
	private String[] imgPaths = {".\\res\\oneDie.png", ".\\res\\twoDie.png", ".\\res\\threeDie.png", ".\\res\\fourDie.png", ".\\res\\fiveDie.png", ".\\res\\sixDie.png"};
	private ArrayList<String> dataRecording = new ArrayList<String>();
	
	//variables for the game: name, score, and the two die, temp names for the initial screen
	private ArrayList<Player> players = new ArrayList<Player>();
	private String tempOneName = "Player One";
	private String tempTwoName = "Player Two";
	private Die leftDie = new Die();
	private Die rightDie = new Die();
	
	//Current Turn, 0 is player one, 1 is player 2
	private int currentTurn = 0;
	
	//record the amount of times it's played
	private int numOfTurns = 0;
	
	//boolean to determine roll button function, roll or restart
	private boolean restartGame = false;
	
	//stage stored outside of start function
	private Stage mainStage;
	
	//elements for statistic page
	private ScrollPane statScene;
	private VBox logHolder;
	
	//all elements of the welcome screen
	private VBox welcomeScene;
	private HBox pOneHBox;
	private HBox pTwoHBox;
	private Text errorMessage;
	private Text welcomeText;
	private Text pOnePrompt;
	private Text pTwoPrompt;
	private TextField pOneNameInput;
	private TextField pTwoNameInput;
	private Text gameDirectionsOne;
	private Text gameDirectionsTwo;
	private Text gameDirectionsThree;
	private Text gameDirectionsFour;
	private Button saveNamesButton;
	private Button startGame;
	
	//all elements of the main game window
	private VBox root;
	private HBox dieImgBox;
	private HBox playerBox;
	private HBox statBox;
	private Text titleText;
	private Text messageToPlayers;
	private Image imgDieOne;
	private Image imgDieTwo;
	private ImageView imgViewOne;
	private ImageView imgViewTwo;
	private Button roll;
	private Button keepLeft;
	private Button keepBoth;
	private Button keepRight;
	private Text pOneScoreText;
	private Text pTwoScoreText;
	private Button seeStats;
	
	//launches the window
	public static void main(String[] args) {
		launch(args);
    }
    
	//creating the main window, exception is for the image path
    @Override
    public void start(Stage primaryStage) throws FileNotFoundException {
        mainStage = primaryStage;
    	mainStage.setTitle("30 or Bust!");
    	
    	welcomeScene = new VBox();
    	welcomeScene.setAlignment(Pos.TOP_CENTER);
    	welcomeScene.setPadding(new Insets(20,20,20,20));
    	welcomeScene.setSpacing(5);
    	
    	pOneHBox = new HBox();
    	pOneHBox.setAlignment(Pos.CENTER);
    	pOneHBox.setPadding(new Insets(10,10,10,10));
    	pOneHBox.setSpacing(10);
        
    	pTwoHBox = new HBox();
    	pTwoHBox.setAlignment(Pos.CENTER);
    	pTwoHBox.setPadding(new Insets(10,10,10,10));
    	pTwoHBox.setSpacing(10);
    	
    	errorMessage = new Text();
    	
    	welcomeText = new Text();
    	welcomeText.setText("Welcome to 30 or Bust!");
    	welcomeText.setFont(Font.font("verdana", FontWeight.BOLD, FontPosture.REGULAR, TITLE_FONT_SIZE));
    	
    	pOnePrompt = new Text();
    	pOnePrompt.setText("Player One's Name:");
    	
    	pTwoPrompt = new Text();
    	pTwoPrompt.setText("Player Two's Name:");
    	
    	pOneNameInput = new TextField();
    	
    	pTwoNameInput = new TextField();
    	
    	gameDirectionsOne = new Text();
    	gameDirectionsOne.setText("The goal of this game is to accumulate a player score of exactly 30. The first player to score exactly 30 is the Winner!");
    	gameDirectionsTwo = new Text();
    	gameDirectionsTwo.setText("You will roll a pair of dice, then you must choose the score of one of the dice or the total of the two dice.");
    	gameDirectionsThree = new Text();
    	gameDirectionsThree.setText("This value is added to your player score. If your score goes over 30, your score is reset to zero.");
    	gameDirectionsFour = new Text();
    	gameDirectionsFour.setText("Player turn changes after each roll of the dice. You win when you accumulate a score of exactly 30.");
    	
    	saveNamesButton = new Button();
    	saveNamesButton.setText("Save Names");
    	saveNamesButton.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
            	saveNames();
            }
        });
    	
    	startGame = new Button();
    	startGame.setText("Start Game");
    	startGame.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
            	switchToGame();
            }
        });
    	startGame.setDisable(true);
    	
    	pOneHBox.getChildren().add(pOnePrompt);
    	pOneHBox.getChildren().add(pOneNameInput);
    	
    	pTwoHBox.getChildren().add(pTwoPrompt);
    	pTwoHBox.getChildren().add(pTwoNameInput);
    	
    	welcomeScene.getChildren().add(welcomeText);
    	welcomeScene.getChildren().add(errorMessage);
    	welcomeScene.getChildren().add(pOneHBox);
    	welcomeScene.getChildren().add(pTwoHBox);
    	welcomeScene.getChildren().add(saveNamesButton);
    	welcomeScene.getChildren().add(gameDirectionsOne);
    	welcomeScene.getChildren().add(gameDirectionsTwo);
    	welcomeScene.getChildren().add(gameDirectionsThree);
    	welcomeScene.getChildren().add(gameDirectionsFour);
    	welcomeScene.getChildren().add(startGame);
    	welcomeScene.setMargin(gameDirectionsOne, new Insets(40,0,0,0));
        
        //root of game, vbox organizes in a vertical layout
        root = new VBox();
        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(20,20,20,20));
        root.setSpacing(30);
        
        //horizontal box for the two die images
        dieImgBox = new HBox();
        dieImgBox.setAlignment(Pos.CENTER);
        dieImgBox.setPadding(new Insets(10,10,10,10));
        dieImgBox.setSpacing(30);
        
        //hbox for the three player buttons
        playerBox = new HBox();
        playerBox.setAlignment(Pos.CENTER);
        playerBox.setPadding(new Insets(10,10,10,10));
        playerBox.setSpacing(30);
        
        //hbox for the scores and stat button
        statBox = new HBox();
        statBox.setAlignment(Pos.CENTER);
        statBox.setPadding(new Insets(10,10,10,10));
        statBox.setSpacing(30);
        
        //title text/player turn text
        titleText = new Text();
        titleText.setText("Player One's Turn");
        titleText.setFont(Font.font("verdana", FontWeight.BOLD, FontPosture.REGULAR, TITLE_FONT_SIZE));
        
        //message like directions or information
        messageToPlayers = new Text();
        messageToPlayers.setText("Player one, roll the dice to start the game.");
        
        //the two die images
        imgDieOne = new Image(new FileInputStream(imgPaths[0]));
        imgViewOne = new ImageView(imgDieOne);
        imgDieTwo = new Image(new FileInputStream(imgPaths[0]));
        imgViewTwo = new ImageView(imgDieTwo);
        
        //roll button
        roll = new Button();
        roll.setText("Roll");
        roll.setFont(Font.font("verdana", FontWeight.BOLD, FontPosture.REGULAR, 20));
        roll.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
            	if(!restartGame) {
	            	int leftNum = leftDie.roll();
	            	int rightNum = rightDie.roll();
	            	
	            	try {
	            		Image imgOne = new Image(new FileInputStream(imgPaths[leftNum-1]));
	                	Image imgTwo = new Image(new FileInputStream(imgPaths[rightNum-1]));
	            		imgViewOne.setImage(imgOne);
	            		imgViewTwo.setImage(imgTwo);
	                }catch(Exception e) {}
	            	
	            	roll.setDisable(true);
	            	
	            	keepLeft.setText("Keep Left: "+leftDie.getFaceVal());
	            	keepBoth.setText("Keep Both: "+(leftDie.getFaceVal()+rightDie.getFaceVal()));
	            	keepRight.setText("Keep Right: "+rightDie.getFaceVal());
	            	
	            	enablePlayerButtons(true);
            	}else {
            		resetVals();
            	}
            }
        });
        
        //keep the left die value button
        keepLeft = new Button();
        keepLeft.setText("Keep Left: 1");
        keepLeft.setFont(Font.font("verdana", FontWeight.NORMAL, FontPosture.REGULAR, SECONDARY_FONT_SIZE));
        keepLeft.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                numClicked(leftDie.getFaceVal(), leftDie.getFaceVal(), rightDie.getFaceVal());
            }
        });
        
        //keep the sum of both dice button
        keepBoth = new Button();
        keepBoth.setText("Keep Both: 2");
        keepBoth.setFont(Font.font("verdana", FontWeight.NORMAL, FontPosture.REGULAR, SECONDARY_FONT_SIZE));
        keepBoth.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
            	numClicked((leftDie.getFaceVal()+rightDie.getFaceVal()), leftDie.getFaceVal(), rightDie.getFaceVal());
            }
        });
        
        //keep the right die value button
        keepRight = new Button();
        keepRight.setText("Keep Right: 1");
        keepRight.setFont(Font.font("verdana", FontWeight.NORMAL, FontPosture.REGULAR, SECONDARY_FONT_SIZE));
        keepRight.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
            	numClicked(rightDie.getFaceVal(), leftDie.getFaceVal(), rightDie.getFaceVal());
            }
        });
        
        //text for player one's score
        pOneScoreText = new Text();
        pOneScoreText.setFont(Font.font("verdana", FontWeight.NORMAL, FontPosture.REGULAR, SCORE_FONT_SIZE));
        pOneScoreText.setText("Player One's Score: 0");
        
        //text for player two's score
        pTwoScoreText = new Text();
        pTwoScoreText.setFont(Font.font("verdana", FontWeight.NORMAL, FontPosture.REGULAR, SCORE_FONT_SIZE));
        pTwoScoreText.setText("Player Two's Score: 0");
        
        //open the stats of the game button
        seeStats = new Button();
        seeStats.setText("Game Stats");
        seeStats.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {    		
            	seeStats.setDisable(true);
            	
            	Stage statStage = new Stage();
        		statStage.setTitle("Game Statistics");
        		statStage.setOnCloseRequest(new EventHandler<WindowEvent>() {
        		    @Override
        		    public void handle(WindowEvent e) {
        		    	seeStats.setDisable(false);
        		    }
        		});
        		
        		statScene = new ScrollPane();
            	
            	logHolder = new VBox();
            	logHolder.setPadding(new Insets(10,10,10,10));
            	logHolder.setSpacing(1);
            	for(int i = 0;i<dataRecording.size();i++) {
            		Text tempText = new Text();
            		tempText.setFont(Font.font("verdana", FontWeight.NORMAL, FontPosture.REGULAR, SECONDARY_FONT_SIZE));
            		tempText.setText(i+": "+dataRecording.get(i));
            		logHolder.getChildren().add(tempText);
            	}
                
                statScene.setContent(logHolder);
                
                statStage.setScene(new Scene(statScene, SCREEN_WIDTH, SCREEN_HEIGHT));
                statStage.show();
            }
        });
        
        //adding everything to the layouts and then the root
        dieImgBox.getChildren().add(imgViewOne);
    	dieImgBox.getChildren().add(imgViewTwo);
        
        playerBox.getChildren().add(keepLeft);
        playerBox.getChildren().add(keepBoth);
        playerBox.getChildren().add(keepRight);
        
        statBox.getChildren().add(pOneScoreText);
        statBox.getChildren().add(seeStats);
        statBox.getChildren().add(pTwoScoreText);
        
        root.getChildren().add(titleText);
        root.getChildren().add(messageToPlayers);
        root.getChildren().add(roll);
        root.getChildren().add(dieImgBox);
        root.getChildren().add(playerBox);
        root.getChildren().add(statBox);
        
        enablePlayerButtons(false);
        
        //set the size and show the window
        mainStage.setScene(new Scene(welcomeScene, SCREEN_WIDTH, SCREEN_HEIGHT));
        mainStage.show();
    }
    
    //adding score based off player's number choice, add to data logger as well, and switch turns
    private void numClicked(int numVal, int left, int right) {
    	Player curPlayer = players.get(currentTurn);
    	Player oppPlayer = players.get(oppositeTurn());
    	
    	String dataRec = curPlayer.getName()+" rolled "+left+" and "+right+". Chose "+numVal+".";
    	
    	boolean overThirty = false;
    	numOfTurns++;
    	curPlayer.addToScore(numVal);
    	
    	if(curPlayer.getScore()==30) {
    		dataRec+=" "+curPlayer.getName()+" wins! "+oppPlayer.getName()+" finished with a score of "+oppPlayer.getScore()+".";
			dataRecording.add(dataRec);
    		
			updateInfo(1);
			return;
		}else if(curPlayer.getScore()>30) {
			curPlayer.setScore(0);
			overThirty = true;
		}
    	
    	currentTurn = oppositeTurn();
    	
    	if(overThirty) {
    		dataRec += " Went over 30, score reset. ";
    		updateInfo(-1);
    	}else {
    		updateInfo(0);
    	}
    	
    	dataRec += " "+players.get(0).getName()+"'s score: "+players.get(0).getScore()+", "+players.get(1).getName()+"'s score: "+players.get(1).getScore()+".";
    	dataRecording.add(dataRec);
    	
    	enablePlayerButtons(false);
    	roll.setDisable(false);
    }
    
    //update the bar of small text on the top of the game
    private void updateInfo(int turnResult) {
    	pOneScoreText.setText(players.get(0).getName()+"'s Score: "+players.get(0).getScore());
		pTwoScoreText.setText(players.get(1).getName()+"'s Score: "+players.get(1).getScore());
    	
		if(turnResult == 1) {
    		gameWin();
    	}else if(turnResult == 0||turnResult==-1||turnResult==2) {
    		titleText.setText(players.get(currentTurn).getName()+"'s Turn");
    		
    		if(turnResult == 0) {
    			messageToPlayers.setText(players.get(currentTurn).getName()+", roll the die to continue playing.");
    		}else if(turnResult == -1) {
    			messageToPlayers.setText(players.get(oppositeTurn()).getName()+" went over 30. Their score is reset to 0.");
    		}else if(turnResult == 2) {
    			messageToPlayers.setText(players.get(currentTurn).getName()+", roll the die to begin the game!");
    		}
    	}
    }
    
    private int oppositeTurn() {
    	if(currentTurn == 0) {
    		return 1;
    	}else {
    		return 0;
    	}
    }
    
    //winner is announced and game is reset
    private void gameWin() {
    	enablePlayerButtons(false);
    	
    	titleText.setText(players.get(currentTurn).getName()+" Wins!");
		messageToPlayers.setText(players.get(currentTurn).getName()+" won the game in "+numOfTurns+" turns.");
		
		restartGame = true;
		
		roll.setText("Restart Game");
		roll.setDisable(false);
    }
    
    //saving names on initial window
    private void saveNames() {
    	if(!pOneNameInput.getText().trim().isEmpty()&&!pTwoNameInput.getText().trim().isEmpty()) {
    		tempOneName = pOneNameInput.getText().trim();
    		tempTwoName = pTwoNameInput.getText().trim();
    		
    		errorMessage.setFill(Color.BLACK);
    		errorMessage.setText("Hi, "+tempOneName+" and "+tempTwoName+"!");
    		
    		startGame.setDisable(false);
    	}else {
    		startGame.setDisable(true);
    		errorMessage.setFill(Color.RED);
    		errorMessage.setText("Please fill out both fields!");
    	}
    }
    
    //start button method, switches to game screen
    private void switchToGame() {
    	players.add(new Player(tempOneName));
		players.add(new Player(tempTwoName));
    	
		dataRecording.add("This is the start of the game log.");
    	updateInfo(2);
    	mainStage.setScene(new Scene(root, SCREEN_WIDTH, SCREEN_HEIGHT));
    }
    
    //resets values if players choose to play another game
    private void resetVals() {
    	restartGame = false;
    	dataRecording.add("Restarting game. Both players reset to 0.");
    	
    	currentTurn = 0;
    	numOfTurns = 0;
    	
    	players.get(0).setScore(0);
    	players.get(1).setScore(0);
    	
    	roll.setText("Roll");
    	updateInfo(2);
    }
    
    //quickly disable/enable the three main game buttons
    private void enablePlayerButtons(boolean enable) {
		keepLeft.setDisable(!enable);
		keepBoth.setDisable(!enable);
		keepRight.setDisable(!enable);
    }
}