import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        //Numbers
        double firstNum = 34;
        double secondNum = 3;
        double result = 0;
        System.out.println("First Number is :" + firstNum);
        System.out.println("Second Number is: " + secondNum);

        //addition
        result = firstNum + secondNum;
        System.out.println("The addition is: " + (result));

        //Subtraction
        result = firstNum - secondNum;
        System.out.println("The Subtraction is: " + (result));

        //Multiplication
        System.out.println("The Multiplication is: " + (firstNum * secondNum));

        //division
        System.out.println("The division  is: " + (firstNum / secondNum));

        //Remainder
        System.out.println("The remainder is: " + (firstNum % secondNum));

        //If statement
        /*
            == equal
            != not equal
            > greater
            >= greater than or equal
            < less than
            =< less than or equal
        */

        if (firstNum == secondNum) {
            System.out.println(firstNum+ " equals "+ secondNum);
        }
        if (firstNum != secondNum) {
            System.out.println("Numbers are not equal.");
        }
        if (firstNum > secondNum) {
            System.out.println("first number is greater than the second number.");
        }
        if (firstNum < secondNum) {
            System.out.println("second number is smaller than the second number.");
        }

        // for loop
        /*
        for (int i=0; i<= 100; i++) {
            if ( i % 4 == 0) {
                System.out.println("Divisible by 4 :" + i);
            }
        }
        */
         //while loop
        /*
        int dice = 1;

        while (dice <=6) {
            if (dice < 6) {
                System.out.println("Not Yatzy.");
            }else {
                System.out.println("Yatzy!");
            }
            dice++;
        }
        */

        //nested loops
        /*
        Scanner scanner = new Scanner(System.in);
        int row;
        int column;
        String symbol ="";
        System.out.println("Enter the rows please: ");
        row = scanner.nextInt();
        System.out.println("Enter the columns please: ");
        column = scanner.nextInt();
        System.out.println("Enter the symbol Please: ");
        symbol = scanner.next();


        for (int i =1; i<=row; i++) {
            for(int j=1; j<=column; j++) {
                System.out.print(symbol + "  ");
            }
            System.out.println();
        }

         */
//        Tree
        Scanner scanner = new Scanner(System.in);
        int height;
        int wood = 0;
        System.out.println("Enter height: ");
        height = scanner.nextInt();

        for(int i=1; i<=height; i++) {
            for(int j=height-1; j>=i; j--){
                System.out.print(" ");
            }
            for(int k=1; k<=i*2-1; k++){
                System.out.print("*");
                wood = k;
            }
            System.out.println();
        }
        for (int i=1; i<=(wood/2)-1; i++){
            System.out.print(" ");
        }
        System.out.print("| |");

        System.out.println();

        for (int i=1; i<=(wood/2)-1; i++){
            System.out.print(" ");
        }
        System.out.print("| |");

        //Enhanced for Loop
//        int[] starsCount = {1, 1, 3, 7, 13, 21, 31, 42};
//        for (int i : starsCount){
//            for(int j=1; j<=i; j++) {
//                System.out.print("*");
//            }
//            System.out.println();
        }

    }
