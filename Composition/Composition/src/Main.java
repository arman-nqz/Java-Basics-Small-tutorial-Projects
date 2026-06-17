public class Main {
    public static void main(String[] args) {
        Tub myTub = new Tub(13);
        System.out.println(myTub.getSize() + " "+myTub.getBubbleColor());

        Bathroom myBathroom = new Bathroom(12);
        System.out.println(myBathroom.getTubMaterial() + " " + myBathroom.getSize());


    }
}