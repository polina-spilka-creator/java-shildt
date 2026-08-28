package shildt.сhapter7overload;
//Overload only means that a method can have the same name,
// but different parameters.
// No matter what value it returns at all
public class Overload1Example {
    public void overloadedMethod () {
        System.out.println("No params");
    }

    public void overloadedMethod (int a) {
        System.out.println("One param " + a);
    }

    public void overloadedMethod (int a, int b) {
        System.out.println("Two params " + a + b);
    }

    public double overloadedMethod (double c) {
        return c;
    }
}
