public class Dog extends Animal {
    //Method Overwriting
    public void makeSound() {
        System.out.println("HOP HOP");
    }
    public void makeSound(String soundType){
        System.out.println("Sound Type: "+soundType);
    }
}
