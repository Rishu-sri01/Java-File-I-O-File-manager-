import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;

public class FileUpdate {

public String fileUpdate(String name, String content) {

    String filePath = "C:\\Users\\Rishabh\\Desktop\\a\\" + name;
    File file = new File(filePath);

    if (file.exists()) {
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new java.io.FileWriter(file));
            bufferedWriter.write(content);
            bufferedWriter.close();
            return "File updated successfully.";
        } catch (IOException e) {
            return "Error updating the file: " + e.getMessage();
        }
    } else {
        return "File does not exist.";
    }
}
}
