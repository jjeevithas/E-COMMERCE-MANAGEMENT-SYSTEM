
package storage;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;

public class DataStorage {

    // Save data into a file
    public static void saveData(Object data, String fileName) {

        try (ObjectOutputStream output =
                new ObjectOutputStream(
                    new FileOutputStream(fileName))) {

            output.writeObject(data);

            System.out.println("Data saved successfully!");

        } catch (IOException e) {

            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    // Load data from a file
    public static Object loadData(String fileName) {

        try (ObjectInputStream input =
                new ObjectInputStream(
                    new FileInputStream(fileName))) {

            return input.readObject();

        } catch (IOException | ClassNotFoundException e) {

            return null;
        }
    }
}
