import java.sql.Array;
import java.util.Arrays;

public class Main {
    public static void main(String[] args){

        // Arrays :
        int [] arrayInt = {1, 6, 7, 78, 34, 56};
        Arrays.sort(arrayInt);
        String [] arrayString = {"Arman","Maryam","Issa","Eli"};
        boolean [] arrayBoolean = {true, false, false, true};


        int[] arrayInt01 = new int[3];
        arrayInt01[0] = 12;
        arrayInt01[1] = 14;
        arrayInt01[2] = 67;

        String[] arrayString01 = new String[3];
        arrayString01[0]= "Hella";
        arrayString01[1]= "Pouria";
        arrayString01[2]= "Eren";
        Arrays.sort(arrayString01);


        // Methods :
        System.out.println("The Length of arrayInt is: " + arrayInt.length);

        for (int i=0; i<arrayInt.length; i++){
            System.out.println("arrayInt["+i+"] is: "+ arrayInt[i]);
        }
        System.out.println();
        System.out.println();


        System.out.println("The Length of arrayString is: " + arrayString.length);

        for (int i=0; i<arrayString.length; i++){
            System.out.println("arrayString["+i+"] is: "+ arrayString[i]);
        }
        System.out.println();
        System.out.println();

        System.out.println("The Length of arrayBoolean is: "+ arrayBoolean.length);

        for (int i=0; i<arrayBoolean.length; i++){
            System.out.println("arrayInt["+i+"] is: "+ arrayBoolean[i]);
        }
        System.out.println();
        System.out.println();

        System.out.println("The Length of arrayInt01 is: " + arrayInt01.length);
        for (int i=0; i<arrayInt01.length; i++) {
            System.out.println("arrayInt01["+i+"] is: "+ arrayInt01[i]);
        }
        System.out.println();
        System.out.println();

        System.out.println("The Length of arrayString01 is: " + arrayString01.length);
        for (int i=0; i<arrayString01.length; i++) {
            System.out.println("arrayInt01["+i+"] is: "+ arrayString01[i]);
        }
        System.out.println();
        System.out.println();
    }
}