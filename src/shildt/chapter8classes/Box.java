package shildt.chapter8classes;

public class Box {
    double width;
    double height;
    double depth;

    Box() {
        System.out.println("Box construction start");
        width = 10;
        height = 10;
        depth = 10;
    }

    Box(double width, double height, double depth) {
        System.out.println("Box construction with params start");
        this.width = width;
        this.height = height;
        this.depth = depth;
    }

    double volume() {
        return width * height * depth;
    }

    void setDimentions(double width, double height, double depth) {
        this.width = width;
        this.height = height;
        this.depth = depth;
    }
}
