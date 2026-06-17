public class Main {

    private static String name;

    public static void main(String[] args) {
        int myValue = -54;
        int mySecondValue = 56;

        System.out.println("Hi dear "+ name);

        System.out.println("The absolute value of " + myValue +" is: "+ Math.abs(myValue));
        System.out.println("The minimum number between "+myValue+" and "+ mySecondValue+" is: "+ Math.min(myValue,mySecondValue));

    }

    public static void setName(String n ){
        name = n;
    }

}