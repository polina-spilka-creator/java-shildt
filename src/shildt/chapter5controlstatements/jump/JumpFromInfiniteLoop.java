package shildt.chapter5controlstatements.jump;

public class JumpFromInfiniteLoop {
    public static void main(String[] args) {
        int i = 0;

        while (true){
            System.out.println("Until i is 100, now it is:" + i);
            if(i == 13) break;
            i++;
        }
        System.out.println("Loop complete.");
    }
}
