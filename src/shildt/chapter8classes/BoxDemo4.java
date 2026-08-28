package shildt.chapter8classes;

public class BoxDemo4 {
    public static void main(String[] args) {
        Box myBox1 = new Box();
        Box myBox2 = new Box();

        double volume;

        myBox1.width = 10;
        myBox1.height = 20;
        myBox1.depth = 15;

        myBox2.width = 3;
        myBox2.height = 6;
        myBox2.depth = 9;

        volume = myBox1.volume();
        System.out.println("Volume of box1 is " + volume);

        volume = myBox2.volume();
        System.out.println("Volume of box1 is " + volume);


    }
}
