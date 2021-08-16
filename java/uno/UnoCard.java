import javax.swing.*;

public class UnoCard extends Card {

    public int num=nums[(int)Math.floor((Math.random()*15))];
    public String name;
    public String color;
    public ImageIcon image;

    public UnoCard(){
        if(num>=1&&num<=12){
            name=names[num];
            color=colors[(int)Math.floor(Math.random()*8)];
        }
        if(num==0||num==13||num==14){
            name=names[num];
            color=colors[(int)Math.floor(Math.random()*4)];
        }

        if(color.equals("Red1")||color.equals("Red2")){
            if(name.equals("Zero")){
                image = new ImageIcon("src\\UnoCards\\redZero.png");
            }
            if(name.equals("One")){
                image = new ImageIcon("src\\UnoCards\\redOne.png");
            }
            if(name.equals("Two")){
                image = new ImageIcon("src\\UnoCards\\redTwo.png");
            }
            if(name.equals("Three")){
                image = new ImageIcon("src\\UnoCards\\redThree.png");
            }
            if(name.equals("Four")){
                image = new ImageIcon("src\\UnoCards\\redFour.png");
            }
            if(name.equals("Five")){
                image = new ImageIcon("src\\UnoCards\\redFive.png");
            }
            if(name.equals("Six")){
                image = new ImageIcon("src\\UnoCards\\redSix.png");
            }
            if(name.equals("Seven")){
                image = new ImageIcon("src\\UnoCards\\redSeven.png");
            }
            if(name.equals("Eight")){
                image = new ImageIcon("src\\UnoCards\\redEight.png");
            }
            if(name.equals("Nine")){
                image = new ImageIcon("src\\UnoCards\\redNine.png");
            }
            if(name.equals("Skip")){
                image = new ImageIcon("src\\UnoCards\\redSkip.png");
            }
            if(name.equals("Reverse")){
                image = new ImageIcon("src\\UnoCards\\redReverse.png");
            }
            if(name.equals("PlusTwo")){
                image = new ImageIcon("src\\UnoCards\\redPlusTwo.png");
            }
        }

        if(color.equals("Yellow1")||color.equals("Yellow2")){
            if(name.equals("Zero")){
                image = new ImageIcon("src\\UnoCards\\yellowZero.png");
            }
            if(name.equals("One")){
                image = new ImageIcon("src\\UnoCards\\yellowOne.png");
            }
            if(name.equals("Two")){
                image = new ImageIcon("src\\UnoCards\\yellowTwo.png");
            }
            if(name.equals("Three")){
                image = new ImageIcon("src\\UnoCards\\yellowThree.png");
            }
            if(name.equals("Four")){
                image = new ImageIcon("src\\UnoCards\\yellowFour.png");
            }
            if(name.equals("Five")){
                image = new ImageIcon("src\\UnoCards\\yellowFive.png");
            }
            if(name.equals("Six")){
                image = new ImageIcon("src\\UnoCards\\yellowSix.png");
            }
            if(name.equals("Seven")){
                image = new ImageIcon("src\\UnoCards\\yellowSeven.png");
            }
            if(name.equals("Eight")){
                image = new ImageIcon("src\\UnoCards\\yellowEight.png");
            }
            if(name.equals("Nine")){
                image = new ImageIcon("src\\UnoCards\\yellowNine.png");
            }
            if(name.equals("Skip")){
                image = new ImageIcon("src\\UnoCards\\yellowSkip.png");
            }
            if(name.equals("Reverse")){
                image = new ImageIcon("src\\UnoCards\\yellowReverse.png");
            }
            if(name.equals("PlusTwo")){
                image = new ImageIcon("src\\UnoCards\\yellowPlusTwo.png");
            }
        }

        if(color.equals("Blue1")||color.equals("Blue2")){
            if(name.equals("Zero")){
                image = new ImageIcon("src\\UnoCards\\blueZero.png");
            }
            if(name.equals("One")){
                image = new ImageIcon("src\\UnoCards\\blueOne.png");
            }
            if(name.equals("Two")){
                image = new ImageIcon("src\\UnoCards\\blueTwo.png");
            }
            if(name.equals("Three")){
                image = new ImageIcon("src\\UnoCards\\blueThree.png");
            }
            if(name.equals("Four")){
                image = new ImageIcon("src\\UnoCards\\blueFour.png");
            }
            if(name.equals("Five")){
                image = new ImageIcon("src\\UnoCards\\blueFive.png");
            }
            if(name.equals("Six")){
                image = new ImageIcon("src\\UnoCards\\blueSix.png");
            }
            if(name.equals("Seven")){
                image = new ImageIcon("src\\UnoCards\\blueSeven.png");
            }
            if(name.equals("Eight")){
                image = new ImageIcon("src\\UnoCards\\blueEight.png");
            }
            if(name.equals("Nine")){
                image = new ImageIcon("src\\UnoCards\\blueNine.png");
            }
            if(name.equals("Skip")){
                image = new ImageIcon("src\\UnoCards\\blueSkip.png");
            }
            if(name.equals("Reverse")){
                image = new ImageIcon("src\\UnoCards\\blueReverse.png");
            }
            if(name.equals("PlusTwo")){
                image = new ImageIcon("src\\UnoCards\\bluePlusTwo.png");
            }
        }

        if(color.equals("Green1")||color.equals("Green2")){
            if(name.equals("Zero")){
                image = new ImageIcon("src\\UnoCards\\greenZero.png");
            }
            if(name.equals("One")){
                image = new ImageIcon("src\\UnoCards\\greenOne.png");
            }
            if(name.equals("Two")){
                image = new ImageIcon("src\\UnoCards\\greenTwo.png");
            }
            if(name.equals("Three")){
                image = new ImageIcon("src\\UnoCards\\greenThree.png");
            }
            if(name.equals("Four")){
                image = new ImageIcon("src\\UnoCards\\greenFour.png");
            }
            if(name.equals("Five")){
                image = new ImageIcon("src\\UnoCards\\greenFive.png");
            }
            if(name.equals("Six")){
                image = new ImageIcon("src\\UnoCards\\greenSix.png");
            }
            if(name.equals("Seven")){
                image = new ImageIcon("src\\UnoCards\\greenSeven.png");
            }
            if(name.equals("Eight")){
                image = new ImageIcon("src\\UnoCards\\greenEight.png");
            }
            if(name.equals("Nine")){
                image = new ImageIcon("src\\UnoCards\\greenNine.png");
            }
            if(name.equals("Skip")){
                image = new ImageIcon("src\\UnoCards\\greenSkip.png");
            }
            if(name.equals("Reverse")){
                image = new ImageIcon("src\\UnoCards\\greenReverse.png");
            }
            if(name.equals("PlusTwo")){
                image = new ImageIcon("src\\UnoCards\\greenPlusTwo.png");
            }
        }

        if(name.equals("PlusFour")){
            image = new ImageIcon("src\\UnoCards\\plusFour.png");
        }
        if(name.equals("Wild")){
            image = new ImageIcon("src\\UnoCards\\wildCard.png");
        }
    }

    public String getName(){
        return name;
    }

    public ImageIcon getImage(){
        return image;
    }

    public String getColor(){
        return color;
    }

    public String toString(){
        return color+" "+name;
    }
}