public class Branch {

    public int[] array= {0,1,2,3,4,5,6,7,8,9,10,11,12,13,14};

    public Branch childLeft;
    public Branch childRight;

    public int intValue;

    public Branch(int index, int shift){
        intValue = array[index + shift];
            shift = shift * 2 + 1 ;
            index = (index + 1) * 2 - 2;
        if(index + shift < array.length) {
            childLeft = new Branch(index, shift);
        }
        if(index + shift + 1 < array.length){
            childRight = new Branch(index + 1, shift);
        }
    }

    public static int currentVal = 0;

//    public Branch(int level){
//        intValue = currentVal++;
//        if(level < 3) {
//            childLeft = new Branch(level + 1);
//            childRight = new Branch(level + 1);
//        }
//    }

    public void printLeft(){
        System.out.println(intValue);
        if(childLeft!=null){
            childLeft.printLeft();
        }
    }

    private void printLevel(int thisLevel, int levelToPrint){
        if(thisLevel == levelToPrint) {
            System.out.print(intValue);
            System.out.print(" ");
        }
        if(childLeft!=null) {
            childLeft.printLevel(thisLevel + 1, levelToPrint);
        }
        if(childRight!=null){
            childRight.printLevel(thisLevel + 1, levelToPrint);
        }
    }

    public void printTree(){
        for(int i = 0; i < 5; ++i){
            printLevel(0, i);
            System.out.println("");
        }
    }


    public int getIntValue(){
        return intValue;
    }
}