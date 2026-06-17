public class Animal {

    //Method Overloading
    public void makeSound() {
        System.out.println("Grr");
    }
    public void makeSound(String soundType) {
        System.out.println(soundType);
    }
    public void makeSound(String soundType, String loudness) {
        System.out.println(soundType +" Loudness: "+ loudness);
    }
}
