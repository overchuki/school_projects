package gamePackage;

public class Die {
	private int numOfSides;
	private int faceVal;
	
	public Die() {
		numOfSides = 6;
		roll();
	}
	
	public Die(int n) {
		numOfSides = n;
		roll();
	}
	
	public int roll() {
		faceVal = (int)(Math.random()*numOfSides)+1;
		return faceVal;
	}
	
	public int getFaceVal() {
		return faceVal;
	}
}