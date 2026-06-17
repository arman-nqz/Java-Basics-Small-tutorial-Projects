import java.io.*;

public class Main {
    public static void main(String[] args) {

        File file = new File("src/file.txt");
        try(FileWriter fileWriter = new FileWriter(file)){
            fileWriter.write("No it's not hard to see.");
            fileWriter.close();

            //Read it all back

            FileReader fileReader = new FileReader(file);
            BufferedReader bufferedReader = new BufferedReader(fileReader);

            String line = null;
            while((line = bufferedReader.readLine()) != null){
                System.out.print(line);
            }


        } catch (IOException e){
            e.printStackTrace();
        }


    }
}