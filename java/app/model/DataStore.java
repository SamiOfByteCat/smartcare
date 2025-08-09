package app.model;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class DataStore {
    private static final String FILE_PATH = "data/users.ser";

    /*public static void saveUsers(List<User> users) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_PATH))) {
            out.writeObject(users);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }*/

    public static void saveUsers(List<User> users) {
        try {
            File directory = new File("data");
            if (!directory.exists()) {
                directory.mkdirs(); // ✅ create the data/ folder
            }

            FileOutputStream fileOut = new FileOutputStream("data/users.ser");
            ObjectOutputStream out = new ObjectOutputStream(fileOut);
            out.writeObject(users);
            out.close();
            fileOut.close();
        } catch (IOException i) {
            i.printStackTrace();
        }
    }



    public static List<User> loadUsers() {
        File file = new File(FILE_PATH);
        if (!file.exists()) return new ArrayList<>();

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE_PATH))) {
            return (List<User>) in.readObject();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}
