
// File Handling in Java

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileHandling {

    public static void main(String[] args) {

        // Creating a new file

        try {

            File c = new File("demo.txt");

            if (c.createNewFile()) {
                System.out.println("File created successfully.");
            } else {
                System.out.println("File already exists.");
            }
        } catch (IOException e) {
            System.out.println("An error occurred while creating the file.");
            e.printStackTrace();
        }

        // Writing data to a file

        try {

            FileWriter w = new FileWriter("demo.txt");

            w.write("This is a test of writing to a file.\nTaking new line.");
            w.close();

            System.out.println("Data written to the file successfully.");
        }

        catch (IOException e) {

            System.out.println("n error occurred while writing to the file.");
            e.printStackTrace();

        }

        System.out.println("ended here.");

    }
}
