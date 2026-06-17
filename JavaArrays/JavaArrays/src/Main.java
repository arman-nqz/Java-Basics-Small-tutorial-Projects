public class Main {
    public static void main(String[] args) {

        int[] numbers = {1,3,4,534,3,212,5,67,8,53,213,123,23,56};
        String[] names = {"Arman","Aymen","Stejsi","Ifrah"};

        System.out.println(numbers.length);
        System.out.println(numbers[11]);

        for (int i=0; i< numbers.length; i++) {
            System.out.println("Array "+ i + " is "+numbers[i]);
        }

        for (int i=0; i< names.length; i++) {
            System.out.println("Array "+ i+" is "+ names[i]);
        }

        int[] myIntArray = new int[6];

        myIntArray[0]=23;
        myIntArray[1]=43;
        myIntArray[2]=67;
        myIntArray[3]=2;
        myIntArray[4]=786;
        myIntArray[5]=89;

        for (int i=0; i<myIntArray.length;i++) {
            System.out.println("Array "+i+" in myIntArray is "+ myIntArray[i]);
        }


    }
}