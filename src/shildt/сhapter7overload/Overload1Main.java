package shildt.сhapter7overload;

public class Overload1Main {
    public static void main(String[] args) {
        Overload1Example test = new Overload1Example();
        test.overloadedMethod();
        test.overloadedMethod(10);
        test.overloadedMethod(10, 20);
        double result = test.overloadedMethod(1.5);
        System.out.println(result);

    }
}
