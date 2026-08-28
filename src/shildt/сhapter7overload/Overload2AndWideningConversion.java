package shildt.сhapter7overload;
// Conversion means there is no need in cast one type to another.
// Java does it automatically
//byte → short → int → long → float → double
//         ↑
//        char
public class Overload2AndWideningConversion {
    void test(){
        System.out.println("No params");
    }

    void test(int a){
        System.out.println("No params");
    }

    void test(double a, double b){
        System.out.println("Ints are converted to doubles");
        System.out.println(a + " and " + b);
    }

    public static void main(String[] args) {
        Overload2AndWideningConversion conversion = new Overload2AndWideningConversion();
        int a = 2, b = 3;
        System.out.println(a + " and " + b);
        conversion.test(a,b);
    }
}
