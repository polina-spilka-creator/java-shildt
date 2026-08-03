package shildt.chapter5controlstatements.iteration;

public class LoopWhileEmptyBody {
    public static void main(String[] args) {
        //find medpoint of numbers

        int i, j;

        i = 100;
        j = 200;

        //find midpoint between i and j
        while(++i < --j); // no body

        System.out.println("midpoint is " + i);
    }


}
