public class week1304  {
    public static void main(String args[])  {
        MountainBike1 mb = new MountainBike1(4, 70, 15);
        mb.speedUp(5);
        mb.setHeight(10);
        mb.applyBrake(20);
        System.out.println(mb.toString());
    }
}

