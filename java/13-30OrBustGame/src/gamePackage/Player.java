package gamePackage;

public class Player {
	private String name;
	private int score;
	
	public Player() {
		name = "player";
		score = 0;
	}
	
	public Player(String n) {
		name = n;
		score = 0;
	}
	
	public String getName() {
		return name;
	}
	
	public int getScore() {
		return score;
	}
	
	public void setName(String n) {
		name = n;
	}
	
	public void setScore(int s) {
		score = s;
	}
	
	public void addToScore(int num) {
		score+=num;
	}
}
