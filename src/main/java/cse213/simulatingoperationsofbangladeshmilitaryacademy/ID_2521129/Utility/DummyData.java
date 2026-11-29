package cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Utility;

import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Cadet.Model.Cadet;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.DrillInstructor.Model.DrillInstructor;

import java.io.File;

public class DummyData {

    public static void main(String[] args) {
        // delete the old file, so running this twice does not save the users twice
        File file = new File(FileReadWrite.USERS_FILE_PATH);
        if (file.exists()) {
            file.delete();
        }

        // userId and cadetId are the same value
        Cadet cadet1 = new Cadet("2521001", "Rahim Uddin", "rahim@bma.edu", "cadet123",
                "2521001", "Batch 80", "01711111111", "01722222222",
                "Dhaka", "Cadet", "3.50", "Alpha");

        Cadet cadet2 = new Cadet("2521002", "Karim Hasan", "karim@bma.edu", "cadet456",
                "2521002", "Batch 80", "01733333333", "01744444444",
                "Chattogram", "Cadet", "3.25", "Bravo");

        DrillInstructor instructor = new DrillInstructor("2520001", "Major Salam", "salam@bma.edu", "drill123",
                "DI-001", "Major", "Alpha", "Parade Drill", "01755555555", 10);

        FileReadWrite.appendObject(FileReadWrite.USERS_FILE_PATH, cadet1);
        FileReadWrite.appendObject(FileReadWrite.USERS_FILE_PATH, cadet2);
        FileReadWrite.appendObject(FileReadWrite.USERS_FILE_PATH, instructor);

        System.out.println("Dummy users saved in " + FileReadWrite.USERS_FILE_PATH);
    }
}