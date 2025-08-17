import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;

public class FileReader {

    public String fileRead(String name) {
        StringBuilder content = new StringBuilder();
        File file = new File("C:\\Users\\Rishabh\\Desktop\\a\\" + name);
        if (!file.exists()) {
            return "This is an invalid file";
        }
        try (BufferedReader bufferedReader = new BufferedReader(new java.io.FileReader(file))) {
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                content.append(line).append("\n");
                System.out.println("Reading line: " + line);

            }
        } catch (IOException e) {
            System.out.println("This is an invalid file");
        }
        return content.toString();
    }

}
