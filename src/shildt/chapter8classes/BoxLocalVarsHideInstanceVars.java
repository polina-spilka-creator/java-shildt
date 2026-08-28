package shildt.chapter8classes;

public class BoxLocalVarsHideInstanceVars {
    int instanceVarOne = 3;

    BoxLocalVarsHideInstanceVars(int instanceVarOne){
        System.out.println(instanceVarOne);
        instanceVarOne = instanceVarOne;
    }

    void printVar() {
        System.out.println(instanceVarOne);
    }

    public static void main(String[] args) {
        BoxLocalVarsHideInstanceVars box = new BoxLocalVarsHideInstanceVars(5);
        box.printVar();
    }

}
