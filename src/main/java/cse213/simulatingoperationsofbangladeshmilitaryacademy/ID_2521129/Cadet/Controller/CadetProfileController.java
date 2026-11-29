package cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Cadet.Controller;

import cse213.simulatingoperationsofbangladeshmilitaryacademy.Common.Model.Users;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Cadet.Model.Cadet;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser.AcademicResult;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser.MedicalProfile;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser.PFTScore;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Utility.AlertHelper;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Utility.FileReadWrite;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;

public class CadetProfileController {
    private static final String BASE = "/cse213/simulatingoperationsofbangladeshmilitaryacademy/";

    @FXML
    private TextField nameTF;
    @FXML
    private TextField addressTF;
    @FXML
    private TextField phonenumberTF;
    @FXML
    private TextField emergencyContactTF;
    @FXML
    private TextArea commissionEligibilityTA;

    private Cadet cadet;

    // called by the dashboard (topic g)
    public void initData(Cadet cadet) {
        this.cadet = cadet;
        nameTF.setText(cadet.getName());
        addressTF.setText(cadet.getAddress());
        phonenumberTF.setText(cadet.getPhone());
        emergencyContactTF.setText(cadet.getEmergencyContact());
    }

    @FXML
    void saveContactinfoButtonOnAction(ActionEvent event) {
        String address = addressTF.getText().trim();
        String phone = phonenumberTF.getText().trim();
        String emergency = emergencyContactTF.getText().trim();

        if (address.isEmpty() || phone.isEmpty() || emergency.isEmpty()) {
            AlertHelper.showError("Please fill in all fields");
            return;
        }
        // placeholder pattern: 11 digits starting with 01
        if (!phone.matches("01\\d{9}")) {
            AlertHelper.showError("Phone number must be 11 digits and start with 01");
            return;
        }
        if (!emergency.matches("01\\d{9}")) {
            AlertHelper.showError("Emergency contact must be 11 digits and start with 01");
            return;
        }

        cadet.setAddress(address);
        cadet.setPhone(phone);
        cadet.setEmergencyContact(emergency);

        // put the updated cadet back into the saved users and rewrite the file
        ArrayList<Users> users = FileReadWrite.readAllObjects(FileReadWrite.USERS_FILE_PATH);
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getUserId().equals(cadet.getUserId())) {
                users.set(i, cadet);
            }
        }
        FileReadWrite.writeAllObjects(FileReadWrite.USERS_FILE_PATH, users);

        AlertHelper.showInfo("Contact information saved");
    }

    @FXML
    void checkElligibilliry(ActionEvent event) {
        String id = cadet.getCadetId();

        // 1. CGPA of published results
        ArrayList<AcademicResult> results = FileReadWrite.readAllObjects(FileReadWrite.RESULTS_FILE_PATH);
        double sum = 0;
        int count = 0;
        for (AcademicResult r : results) {
            if (r.getCadetId().equals(id) && r.isPublished()) {
                sum += r.calculateGPA();
                count++;
            }
        }
        double cgpa = count == 0 ? 0 : sum / count;
        boolean academicOk = count > 0 && cgpa >= 2.50;

        // 2. all PFT tests passed
        ArrayList<PFTScore> scores = FileReadWrite.readAllObjects(FileReadWrite.PFT_FILE_PATH);
        int pftCount = 0;
        boolean pftOk = true;
        for (PFTScore s : scores) {
            if (s.getCadetId().equals(id)) {
                pftCount++;
                if (!s.isPassed()) {
                    pftOk = false;
                }
            }
        }
        if (pftCount == 0) {
            pftOk = false;
        }

        // 3. medical fitness
        ArrayList<MedicalProfile> profiles = FileReadWrite.readAllObjects(FileReadWrite.MEDICAL_FILE_PATH);
        boolean medicalOk = false;
        for (MedicalProfile p : profiles) {
            if (p.getCadetId().equals(id) && p.getFitnessStatus().equals("Fit")) {
                medicalOk = true;
            }
        }

        boolean eligible = academicOk && pftOk && medicalOk;

        commissionEligibilityTA.setText("Academic (CGPA " + String.format("%.2f", cgpa) + "): "
                + (academicOk ? "OK" : "Not met")
                + "\nPFT: " + (pftOk ? "OK" : "Not met")
                + "\nMedical: " + (medicalOk ? "OK" : "Not met")
                + "\n\nResult: " + (eligible ? "ELIGIBLE for commissioning" : "NOT ELIGIBLE"));
    }

    @FXML
    void backButtonOnAction(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(
                    BASE + "ID_2521129/Cadet/CadetDashboardView.fxml"));
            Parent root = loader.load();
            CadetDashboardController controller = loader.getController();
            controller.initData(cadet);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}