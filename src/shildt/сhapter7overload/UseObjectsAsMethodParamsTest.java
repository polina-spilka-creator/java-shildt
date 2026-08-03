package shildt.сhapter7overload;

public class UseObjectsAsMethodParamsTest {
    public static void main(String[] args) {
        UseObjectsAsMethodParams test1 = new UseObjectsAsMethodParams(100, 22);
        UseObjectsAsMethodParams test2 = new UseObjectsAsMethodParams(100, 22);
        UseObjectsAsMethodParams test3 = new UseObjectsAsMethodParams(10, 2);

        System.out.println(test1.equalTo(test2));
        System.out.println(test1.equalTo(test3));
    }
}
