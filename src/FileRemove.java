import java.io.File;

public class FileRemove {
    public String FileUpdate(String name, String content) {

        String filePath = "C:\\Users\\Rishabh\\Desktop\\a\\"+name;
        File file = new File(filePath);

        if (file.exists()) {
            if (file.delete()) {
                return "File deleted successfully.";
            } else {
                return "Failed to delete the file.";
            }
        } else {
            return "File does not exist.";
        }
    }
}
