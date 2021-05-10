public class Square {

    //-2 for grey game over
    //-1 for blank
    //0 for snake block
    //1 for food block
    private int status;

    public Square(){
        status=-1;
    }

    public int getStatus(){
        return status;
    }

    public void setStatus(int s){
        status=s;
    }
}