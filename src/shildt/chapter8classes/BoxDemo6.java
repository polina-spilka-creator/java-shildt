package shildt.chapter8classes;

public class BoxDemo6 {
    public static void main(String[] args) {
        Box myBox1 = new Box();
        Box myBox2 = new Box();

        double vol;
        vol = myBox1.volume();
        System.out.println("Box 1 volume is" + vol);
        vol = myBox2.volume();
        System.out.println("Box 2 volume is " + vol);
    }
}
