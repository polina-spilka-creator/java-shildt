package shildt.chapter8classes;

public class CalcSquare {

    static int square(int i){
        return i*i;
    }

    public static void main(String[] args) {
        int x, y;
        x = square(5);
        y = square(9);
        System.out.println(x);
        System.out.println(y);
    }
}
