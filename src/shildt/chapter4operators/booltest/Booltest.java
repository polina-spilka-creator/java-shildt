package shildt.chapter4operators.booltest;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Booltest {
    public static void main(String[] args) {
        boolean a = true;
        boolean b = false;
        boolean c = a|b;
        boolean d = a & b;
        boolean e = a ^ b;
        boolean f = (!a & b) | (a & !b);
        boolean g = !a;

        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("a|b = true ---" + c);
        System.out.println("a&b = false ---" + d);
        System.out.println("a^b = true ---" + e);
        System.out.println("!a&b|a&!b = true ---" + f);
        System.out.println("!a = false ----" + g);
    }
}