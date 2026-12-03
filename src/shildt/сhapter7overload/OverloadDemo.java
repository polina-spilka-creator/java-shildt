package shildt.сhapter7overload;

public class OverloadDemo {

    public void test() {
        System.out.println("No parameters");
    }

    public void test(int a) {
        System.out.println("One parameter: " + a);
    }

    public void test(int a, int b) {
        System.out.println("Two parameters: " + a + " " + b);
    }

    public double test(double a) {
        System.out.println("One double parameter: " + a);
        return a;
    }

}
