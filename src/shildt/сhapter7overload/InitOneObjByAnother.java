package shildt.сhapter7overload;

public class InitOneObjByAnother {
    double a;
    double b;

    InitOneObjByAnother(){
        a = -1;
        b = -1;
    }

    InitOneObjByAnother(double a, double b){
        this.a = a;
        this.b = b;
    }
    //HERE IS THE ACTUAL EXAMPLE
    InitOneObjByAnother(InitOneObjByAnother initOneObjByAnother){
        this.a = initOneObjByAnother.a;
        this.b = initOneObjByAnother.b;
    }
}
