package shildt.chapter5controlstatements.jump;

public class JumpFromTheLoopUsingBreak {
    public static void main(String[] args) {
        for(int i =0; i < 10; i++){
            if(i==5) break;
            System.out.println("This is i = " +i);
        }
        System.out.println("Loop complete.");
    }
}
