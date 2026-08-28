package shildt.chapter8classes;

public class BoxDemo3 {
    public static void main(String[] args) {
       BoxWithMethod box1 = new BoxWithMethod();
       BoxWithMethod box2 = new BoxWithMethod();

       box1.width = 10;
       box1.height = 20;
       box1.depth = 15;

       box2.width = 3;
       box2.height = 6;
       box2.depth = 9;

       box1.volume();
       box2.volume();

    }
}
