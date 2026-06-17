import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int height = 10;
        System.out.println("Enter the Height of the tree Please: ");
        height = scanner.nextInt();

        int wood = 0;
        for (int i=1; i<=height; i++) {
            for (int k=height; k>=i; k--){
                System.out.print(" ");
            }
            for (int j=1; j<=i*2-1; j++){
                System.out.print("*");
                wood = j;
            }
            System.out.println();
        }
        for (int i=1; i<=(wood/2)-1;i++) {
            System.out.print(" ");
        }
        System.out.print("| |");
    }
}