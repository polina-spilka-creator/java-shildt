package shildt.chapter8classes;

public class BoxDemo5 {
    public static void main(String[] args) {
        Box myBox1 = new Box();
        Box myBox2 = new Box();
        double vol;

        myBox1.setDimentions(10,20,15);
        myBox2.setDimentions(3,6,9);

        vol = myBox1.volume();
        System.out.println("This is the volume of the first box: " + vol);
        vol = myBox2.volume();
        System.out.println("This is the volume of the second box: " + vol);

    }
}
