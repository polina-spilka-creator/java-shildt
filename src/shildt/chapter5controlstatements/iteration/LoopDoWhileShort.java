package shildt.chapter5controlstatements.iteration;

public class LoopDoWhileShort {
    public static void main(String[] args) {
        int n = 10;
        do{
            System.out.println("tick" + n);
        } while (--n > 0);
    }
}
