package shildt.сhapter7overload;

public class OverloadedConstructorsClass {
    double width;
    double heigt;
    double depth;

    OverloadedConstructorsClass(double width, double heigt, double depth) {
        this.width = width;
        this.heigt = heigt;
        this.depth = depth;
    }

    OverloadedConstructorsClass(){
        this.width = -1;
        this.heigt = -1;
        this.depth = -1;
    }
    OverloadedConstructorsClass(double len) {
        this.width = this.heigt = this.depth = len;
    }

    double volume() {
        return width * heigt * depth;
    }
}
