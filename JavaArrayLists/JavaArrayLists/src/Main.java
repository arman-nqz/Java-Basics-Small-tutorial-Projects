import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> animals = new ArrayList<>();
        ArrayList<String> cars = new ArrayList<>();

        cars.add("BMW");
        cars.add("MVM");
        cars.add("Mazerati");


        animals.add("Dog");
        animals.add("Chicken");
        animals.add("Cow");
        animals.add("Donkey");
        animals.add(2,"Akhond");

        if(animals.isEmpty()){
            System.out.println("No animals found.");
        }

        if (animals.contains("Dog")){
            animals.remove("Dog");
            animals.remove("DOg");
            animals.add("Cat");
        }

        System.out.println("Total number of animals is: "+ animals.size());
        for (String animal : animals) {
            System.out.println("Animal name: "+ animal);
        }
        System.out.println("First animal is: "+ animals.get(0));
        System.out.println("Last animal is: "+ animals.get((animals.size())-1));

        Collections.sort(animals);

        for(String animal:animals){
            System.out.println("Animals after Sorting: "+animal);
        }
        for (String car: cars) {
            System.out.println(car);
        }

    }
}