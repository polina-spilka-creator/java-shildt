package shildt.сhapter7overload;

public class OverloadShowage {
    public static void main(String[] args) {
        OverloadTest test = new OverloadTest();
        test.overloadedMethod();
        test.overloadedMethod(1);
        test.overloadedMethod(1, 2);
        double result = test.overloadedMethod(1.5);
        System.out.println(result);

    }
}
