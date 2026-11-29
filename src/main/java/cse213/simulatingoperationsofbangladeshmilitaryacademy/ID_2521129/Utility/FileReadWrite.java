package cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Utility;

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class FileReadWrite {

    public static final String USERS_FILE_PATH = "users.bin";

    // save one object at the end of the file
    public static void appendObject(String filePath, Object obj) {
        try {
            File file = new File(filePath);
            boolean fileHasData = file.exists() && file.length() > 0;

            FileOutputStream fos = new FileOutputStream(file, true);
            ObjectOutputStream oos;

            if (fileHasData) {
                oos = new AppendableObjectOutputStream(fos);
            } else {
                oos = new ObjectOutputStream(fos);
            }

            oos.writeObject(obj);
            oos.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // load all objects from the file into an ArrayList
    @SuppressWarnings("unchecked")
    public static <T> ArrayList<T> readAllObjects(String filePath) {
        ArrayList<T> list = new ArrayList<>();
        File file = new File(filePath);

        if (!file.exists() || file.length() == 0) {
            return list;
        }

        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file));
            while (true) {
                try {
                    list.add((T) ois.readObject());
                } catch (EOFException e) {
                    break;
                }
            }
            ois.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}