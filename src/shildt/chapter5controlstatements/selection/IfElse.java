package shildt.chapter5controlstatements.selection;

public class IfElse {
    public static void main(String[] args) {
        if(true) System.out.println("First if");
        int i = 1;

        if(i == 2) System.out.println("Second if");
        else System.out.println("Third if");

        if (i==3) System.out.println("Fourth if");
        else if (i == 5) System.out.println("Fifth if");
        else if (i == 6) System.out.println("Sixth if");
        else System.out.println("Seventh if");
    }
}
