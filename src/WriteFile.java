import java.io.FileWriter;
import java.io.IOException;

public class WriteFile {
    public static void main(String[] args) {
        String filename = "data.txt";

        try {
            FileWriter writer = new FileWriter(filename);
            writer.write("Ini adalah teks yang ditulis ke dalam file data.txt\n");
            writer.write("Program ini melakukan write menggunakan Java.\n");
            writer.close();

            System.out.println("File berhasil dibuat dan ditulis.");

        } catch (IOException e) {
            System.out.println("Terjadi kesalahan I/O saat menulis file: " + e.getMessage());
        }
    }
}

