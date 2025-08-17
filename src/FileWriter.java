// File: src/FileWriter.java


import java.io.*;

public class FileWriter {

public void fileWrite(String name, String content){

    File file= new File("C:\\Users\\Rishabh\\Desktop\\a\\"+name);
    try {
        if (!file.exists()) {
            file.createNewFile();
        }
        FileWriter fileWriter = new FileWriter();


        BufferedWriter bufferedWriter = new BufferedWriter(new java.io.FileWriter(file));
        bufferedWriter.write(content);
        bufferedWriter.close();
        System.out.println("File written successfully");
    } catch (IOException e) {
        System.out.println(" This is invalid file ");
    }
}
}
