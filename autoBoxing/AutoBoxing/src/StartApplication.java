import java.util.ArrayList;

public class StartApplication {
    public static void main(String[] args) {
        // primitive data types : int, char, long, double, float, boolean, byte ...
        // Integer, Characters, Long, Double, Boolean, Byte ...

        int i = 32;

        //Autoboxing Happening automatically
        ArrayList<Integer> myArray = new ArrayList();
        myArray.add(i);

        int myItem = myArray.get(0);


        char myChar = 'D';
        Character myCharacter = myChar;

        char recoverMyChar = myCharacter.charValue();
        System.out.println(recoverMyChar);
        System.out.println(myCharacter);
        System.out.println(myChar);


    }
}