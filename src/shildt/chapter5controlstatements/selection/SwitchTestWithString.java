package shildt.chapter5controlstatements.selection;

public class SwitchTestWithString {
    public static void main(String[] args) {
        String str = "two";
        //don’t use strings in a switch unnecessarily!
        switch (str) {
            case "one":
                System.out.println("one");
                break;
            case "two":
                System.out.println("two");
                break;
            case "three":
                System.out.println("three");
                break;
            default:
                System.out.println("no match");
                break;
        }
    }
}
