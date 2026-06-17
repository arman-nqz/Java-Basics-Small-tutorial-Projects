public class Dog extends Canine implements Pet{
    @Override
    public void beFriendly() {
        System.out.println("Friendly Dog.");
    }
    public void play() {
        System.out.println("Playful Dog.");
    }
}
