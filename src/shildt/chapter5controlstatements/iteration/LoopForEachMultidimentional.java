package shildt.chapter5controlstatements.iteration;

public class LoopForEachMultidimentional {
    public static void main(String[] args) {
        int [][] nums = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int sum = 0;

        for (int[] eachInnerArray : nums){
            for (int x: eachInnerArray){
                System.out.println(x);
            }
        }
        int a [], b;
    }
}
