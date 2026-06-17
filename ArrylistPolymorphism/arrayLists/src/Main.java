import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> animals = new ArrayList<>();

        animals.add("Dog");
        animals.add("Pussy");
        animals.add("Lama");
        animals.add("Donkey");
        animals.add("Sheep");

        for(String animal : animals){
            System.out.println(animal);
        }

        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(4);
        numbers.add(3);
        numbers.add(47);
        numbers.add(12);

        for(int number:numbers){
            System.out.println(number);
        }

        ArrayList<String> workers = new ArrayList<>();
        workers.add("Ehsan");
        workers.add("Hannas");
        workers.add("Naddie");
        workers.add("Ahmagh");

        if(workers.isEmpty()){
            System.out.println("Workers ArrayList is empty!!!");
        } else if(workers.contains("Ahmagh")){
            workers.remove("Ahmagh");
            workers.add("Ali");
        }
        workers.remove(2);
        workers.add(2, "Ahmad ali jamal naser");

        if(workers.isEmpty()==false){
            for(String worker : workers){
                System.out.println(worker);
            }
        }

    }
}