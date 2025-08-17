import java.util.Scanner;

public class Menu {
    Scanner sc = new Scanner(System.in);


    public void displayMenu() {



        System.out.println("Welcome to the File Management System!");

        System.out.println("Welcome to the Menu!");
        System.out.println("1. File Writer");
        System.out.println("2. File Reader");
        System.out.println("3. File Update");


        System.out.println("5. Exit");

        int enteredValue = sc.nextInt();
        run( enteredValue);


    }


    public void run(int enteredValue) {
        switch (enteredValue) {
            case 1: {
                System.out.println("You selected File Writer.");
                System.out.println("Please enter the file name:");
                String fileName = sc.next();
                sc.nextLine(); // Consume the newline character left by nextInt()
                System.out.println("Please enter the content to write:");
                String content = sc.nextLine();
                FileWriter fileWriter = new FileWriter();
                fileWriter.fileWrite(fileName + ".txt", content);
                displayMenu();
                break;
            }

            case 2: {
                System.out.println("You selected File Reader.");
                System.out.println("You have selected File Reader.");
                System.out.println("Please enter the file name to read:");
                String readFileName = sc.next();
                FileReader fileReader = new FileReader();

                String fileContent = fileReader.fileRead(readFileName + ".txt");
                if (fileContent.equals("This is an invalid file")) {
                    System.out.println("Error: " + fileContent);
                } else {
                    System.out.println("File content:\n" + fileContent);
                }
                displayMenu();
                break;
            }
            case 5:
                System.out.println("Exiting...");
                System.exit(0);
            default:
                System.out.println("Invalid choice. Please try again.");
            case 4:
            {
                System.out.println("You selected File Remove.");
                System.out.println("Please enter the file name to remove:");
                String removeFileName = sc.next();
                FileRemove fileRemove = new FileRemove();
                String result = fileRemove.FileUpdate(removeFileName + ".txt", "");
                System.out.println(result);
                displayMenu();
                break;
            }
            case 3:
            {
                System.out.println("You selected File Update.");
                System.out.println("Please enter the file name to update:");
                String updateFileName = sc.next();
                sc.nextLine(); // Consume the newline character left by nextInt()
                System.out.println("Please enter the new content:");
                String newContent = sc.nextLine();
                FileUpdate fileUpdate = new FileUpdate();
                String updateResult = fileUpdate.fileUpdate(updateFileName + ".txt", newContent);
                System.out.println(updateResult);
                displayMenu();
                break;
            }
        }



        // Here you can add logic to handle user input and call the appropriate methods
        // For example, you can use a Scanner to read user input and then call the FileWriter or FileReader methods.
    }
}

