import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class Main {
    public static void main(String[] args){

        File file = new File("src/Text.txt");

        try(FileInputStream fileInputStream = new FileInputStream(file)){
            System.out.println("Total size to read in byte is: " + fileInputStream.available());

            int content;
            while((content = fileInputStream.read()) != -1){
                System.out.print((char) content);
            }

        } catch(IOException e){
            e.printStackTrace();
        }

        File numbers = new File("src/Number.txt");

        try(FileInputStream fileInputStreamNumbers = new FileInputStream(numbers)){

            System.out.println("\n\nTotal size to read in bytes is: " + fileInputStreamNumbers.available());

            int contentNumbers;
            while((contentNumbers = fileInputStreamNumbers.read()) != -1){
                System.out.print((char) contentNumbers);
            }

        }catch (IOException e){
            e.printStackTrace();
        }

    }
}