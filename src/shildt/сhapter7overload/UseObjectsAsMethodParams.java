package shildt.сhapter7overload;

public class UseObjectsAsMethodParams {
    int a, b;

    UseObjectsAsMethodParams(int a, int b){
        this.a = a;
        this.b = b;
    }

    boolean equalTo(UseObjectsAsMethodParams other){
        if(this.a == other.a && this.b == other.b) return true;
        return false;
    }
}
