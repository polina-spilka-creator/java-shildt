package shildt.сhapter7overload;

public class Overload {
    public static void main(String[] args) {
        OverloadDemo ob = new OverloadDemo();
        double result;

        //call all versions of test()
        ob.test();
        ob.test(10);
        ob.test(10, 20);
        ob.test(123.2);
        result = ob.test(123.2);
        System.out.println("Result of ob.test(123.2): " + result);

    }
}
