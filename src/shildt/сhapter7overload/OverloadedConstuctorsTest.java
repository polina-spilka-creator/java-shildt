package shildt.сhapter7overload;

public class OverloadedConstuctorsTest {
    public static void main(String[] args) {
        OverloadedConstructorsClass overloadedConstructorsClass1 = new OverloadedConstructorsClass(10, 20, 15);
        OverloadedConstructorsClass overloadedConstructorsClass2 = new OverloadedConstructorsClass();
        OverloadedConstructorsClass overloadedConstructorsClass3 = new OverloadedConstructorsClass(7);

        double volume;

        volume = overloadedConstructorsClass1.volume();
        System.out.println(volume);

        volume = overloadedConstructorsClass2.volume();
        System.out.println(volume);

        volume = overloadedConstructorsClass3.volume();
        System.out.println(volume);



    }
}
