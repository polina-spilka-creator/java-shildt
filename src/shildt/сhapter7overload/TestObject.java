package shildt.сhapter7overload;

public class TestObject {
    int a, b;

    TestObject(int a, int b) {
        this.a = a;
        this.b = b;
    }

    boolean equalTo(TestObject o){
        if(o.a == this.a && o.b == this.b){
            return true;
        }
        return false;
    }
}
