import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class ReadFile {
    public static void main(String[] args) {
        String filename = "data.txt";

        try {
            BufferedReader reader = new BufferedReader(new FileReader(filename));
            String line;

            System.out.println("Isi dari data.txt:");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            reader.close();

        } catch (FileNotFoundException e) {
            System.out.println("Error: File tidak ditemukan!");
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan I/O saat membaca file: " + e.getMessage());
        }
    }
}

