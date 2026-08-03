package shildt.chapter4operators.shortcircuitlogicaloperators;

public class ShortCircuit {
    public static void main(String[] args) {
        int a = 5;
        if (a != 0 && 10/a == 2) {
            System.out.println("Second condition is avaluated");
        }
        int b = 0;
        if (b == 0 || 5==6 )
            System.out.println("Second condition is not avaluated");

        if (b==0 && a++ ==6 )
            System.out.println("Not printed");
        else
            System.out.println("Printed");
        if (b==0 & a++ ==6 )
            System.out.println("Not printed");
        else
            System.out.println("Printed");

    }
}
