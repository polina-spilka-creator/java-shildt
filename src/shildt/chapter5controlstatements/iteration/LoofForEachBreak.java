package shildt.chapter5controlstatements.iteration;

public class LoofForEachBreak {
    public static void main(String[] args) {
        int sumOfFive = 0;
        int [] nums = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        for (int i : nums){
            System.out.println("Less than 5: " + i);
            if (i == 5) break;
        }
    }
}
