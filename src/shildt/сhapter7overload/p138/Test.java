package shildt.сhapter7overload.p138;

public class Test {
    int a;

    Test(int i){
        a = i;
    }

    Test incrByTen(){
        return new Test(a+10);
    }
}
