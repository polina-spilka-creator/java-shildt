package shildt.chapter4operators.bitwise;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Bitwise {
    public static void main(String[] args) {
        int a = 1;
        int b = 2;
        int c = 3;

        a |= 4;
        b >>= 1;
        c <<= 1;


        System.out.println("a = 1 | 100 = 101 = 5 то есть в 10тичной системе - " + a);
        System.out.println("b = " + b);

        System.out.println("c = 11 << 1 = 110 то есть в десятичной системе - " + c);
        a ^= c;
        System.out.println("a = 5 = 101, c = 6 = 110, тогда a ^ c = 11, в десятичной системе = " + a);

    }
}