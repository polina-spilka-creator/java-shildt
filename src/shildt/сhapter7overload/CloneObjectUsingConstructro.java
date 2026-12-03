package shildt.сhapter7overload;

public class CloneObjectUsingConstructro {
    public static void main(String[] args) {
        InitOneObjByAnother initOneObjByAnother1 = new InitOneObjByAnother(1,2);
        InitOneObjByAnother initOneObjByAnother2 = new InitOneObjByAnother(initOneObjByAnother1);

    }
}
