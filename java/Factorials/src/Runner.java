public class Runner {

    public static void main(String[] args){

        System.out.println(factorialsWithForLoop(9));
        factorialsRecursivly(9,1);
        System.out.println(total);
    }

    public static int factorialsWithForLoop(int x){
        int total=1;
        for(int i = 2;i<=x;i++){
            total*=i;
        }
        return total;
    }

    private static int total=1;

    public static void factorialsRecursivly(int fin,int current){
        if(current<=fin){
            total*=current;
            factorialsRecursivly(fin,current+1);
        }
    }
}
