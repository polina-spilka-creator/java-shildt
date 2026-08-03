package shildt.chapter5controlstatements.selection;

public class SwitchTestNested {
    public static void main(String[] args) {
        int target = 1;
        switch (target) {
            case 1:
                System.out.println("First try");
                switch (target){
                    case 1:
                        System.out.println("second from first try");
                        break;
                    case 3:
                        System.out.println("no tries");
                        break;
                }
                break;
            case 2:
                System.out.println("Second try");
        }
    }
}
