package shildt.сhapter7overload;
//Overloading of constructors example:
public class OverloadCons {
    public static void main(String [] args) {
        Box mybox1 = new Box(10, 20, 15);
        Box mybox2 = new Box();
        Box mybox3 = new Box(7);

        double vol;

        //get volume fo first box
        vol = mybox1.volume();
        System.out.println("Volume of box1: " + vol);

        vol = mybox2.volume();
        System.out.println("Volume of box2: " + vol);

        vol = mybox3.volume();
        System.out.println("Volume of box3: " + vol);
    }
}
