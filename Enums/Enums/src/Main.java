import java.util.Scanner;

public class Main {

    public enum Members {Parsa, Pakan, Ali};
    public static Members selectedPerson;

    /*
    public static final int Parsa = 1;
    public static final int Pakan = 2;
    public static final int Ali = 3;
    */


    public static void main(String[] args) {

        selectedPerson = Members.Ali;

        if(selectedPerson.equals(Members.Parsa)){
            System.out.println("Parsa");
        }
        if(selectedPerson.equals(Members.Pakan)){
            System.out.println("Pakan");
        }
        if(selectedPerson.equals(Members.Ali)){
            System.out.println("Ali");
        }


        /*
        System.out.println("Select from 1-3: ");

        Scanner myObj = new Scanner(System.in);
        int selectedPerson = myObj.nextInt();

        if (selectedPerson == 3) {
            System.out.println("Ali");
        } else if(selectedPerson == 1) {
            System.out.println("Parsa");
        } else if(selectedPerson == 2) {
            System.out.println("Pakan");
        } else {
            System.out.println("Wrong!!");
        }
         */

    }
}