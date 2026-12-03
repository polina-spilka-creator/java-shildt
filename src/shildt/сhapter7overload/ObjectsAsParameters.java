package shildt.сhapter7overload;

public class ObjectsAsParameters {
    public static void main(String[] args) {
        TestObject object1 = new TestObject(100, 22);
        TestObject object2 = new TestObject(100, 22);
        TestObject object3 = new TestObject(-1, -1);

        System.out.println("ob1== ob2: " + object1.equalTo(object2));
        System.out.println("ob1== ob3: " + object1.equalTo(object3));
    }
}
