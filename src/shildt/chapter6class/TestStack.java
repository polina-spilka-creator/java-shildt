package shildt.chapter6class;

public class TestStack {
    public static void main(String[] args) {
        Stack stack1 = new Stack();
        Stack stack2 = new Stack();

        for(int i = 0;i <10;i++) stack1.push(i);
        for(int j = 10;j<20;j++) stack2.push(j);

        System.out.println("Stack 1: ");
        for (int i = 0; i< 10; i++){
            System.out.print(stack1.pull() + " ");
        }

        System.out.println("\nStack 2: ");
        for (int i = 0; i< 10; i++){
            System.out.print(stack2.pull() + " ");
        }
    }
}
