public class Runner {

    public static void foo(IntHolder a){
        a.val = a.val + 1;
        System.out.println(a.val);
    }

    public static void main(String[] args){
        Branch root = new Branch(0,0);
        //Branch root = new Branch(0, 0);
        //root.printLeft();
        root.printTree();
    }
}