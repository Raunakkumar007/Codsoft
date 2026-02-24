import java.io.FileWriter;
import java.io.IOException;

public class FileManager {

    public static void saveResult(String data) {
        try (FileWriter writer = new FileWriter("results.txt", true)) {  // true = append mode
            writer.write(data + "\n---------------------\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}