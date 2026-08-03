package shildt.chapter5controlstatements.returnFromMethod;

public class Return {
    public static void main(String[] args) {
        boolean t = true;
        System.out.println("Before the return");
        if(t) return;
        System.out.println("After return - This won't be executed");
    }
}
