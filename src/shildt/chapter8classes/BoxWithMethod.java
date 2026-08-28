package shildt.chapter8classes;

public class BoxWithMethod {
    double width;
    double height;
    double depth;

    void volume() {
        System.out.println("Volume is ");
        System.out.println(width * height * depth);
    }
}
