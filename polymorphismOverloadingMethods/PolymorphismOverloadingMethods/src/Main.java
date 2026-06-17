public class Main {
    public static void main(String[] args) {
        Dog myDog = new Dog();
        myDog.makeSound();
        myDog.makeSound("Woof!", "Med");
        myDog.makeSound("Brr");

        //
        Cat myCat = new Cat();
        Vet myVet = new Vet();

        System.out.println("Give shout animal object!");
        myVet.giveShot(myCat);
        myVet.giveShot(myDog);
    }
}