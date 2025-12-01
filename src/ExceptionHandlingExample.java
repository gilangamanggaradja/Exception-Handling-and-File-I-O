import java.io.FileReader;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ExceptionHandlingExample {

    public static void main(String[] args) {

        String filename = "data.txt";

        try {
            BufferedReader reader = new BufferedReader(new FileReader(filename));
            String line;

            System.out.println("Membaca isi file dengan exception handling:");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            reader.close();

        } catch (FileNotFoundException e) {
            System.out.println("Error: File tidak ditemukan! (FileNotFoundException)");
        } catch (IOException e) {
            System.out.println("Error: Terjadi kesalahan I/O! (IOException)");
        }
    }
}

