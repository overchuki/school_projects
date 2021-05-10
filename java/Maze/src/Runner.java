public class Runner {

    private static String floor="_";
    private static String wall="|";
    private static String blank=" ";

    private static String[][] grid = new String[10][20];

    private static int[] takenRows=new int[10];
    private static int[] takenColumns=new int[20];

    public static void main(String[] args){

        takenRows[0]=1;
        takenRows[9]=1;

        takenColumns[0]=1;
        takenColumns[19]=1;

        for (int i = 0;i<10;i++){

        }
    }

//        String current;
//        String previous="";
//
//        int previousWall=0;
//        int currentWall=0;
//
//        for(int i = 0;i<10;i++){
//            for(int j = 0;j<20;j++){
//
//                if(Math.random()<=0.5&&!previous.equals(wall)){
//                    current=wall;
//                }else{
//                    current=floor;
//                }
//
//                if((i==0||i==9)||(j==1||j==18)){
//                    current=floor;
//                }
//
//                if(j==0&&i!=0){
//                    current=wall;
//                }else if(j==19){
//                    current=wall;
//                }
//
//                if(i==0&&j==19){
//                    current=floor;
//                }
//                if((j>0&&current.equals(wall))&&(i!=0&&i!=9)&&!grid[i-1][j].equals(wall)){
//                    currentWall=j;
//                    int randomSpot = previousWall + (1 + ((int) Math.floor(Math.random() * (currentWall - previousWall - 1))));
//                    grid[i][randomSpot]=blank;
//                    previousWall=currentWall;
//                }
//
//                grid[i][j]=current;
//                previous=current;
//            }
//            previous="";
//            previousWall=0;
//            currentWall=0;
//        }
//
//        grid[0][(int)(Math.random()*20)]=blank;
//        grid[9][(int)(Math.random()*20)]=blank;
//
//        for(int i = 0;i<10;i++){
//            for(int j = 0;j<20;j++){
//                System.out.print(grid[i][j]);
//            }
//            System.out.println();
//        }
}
