package cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Cadet.Controller;

import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Cadet.Model.Cadet;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser.MedicalProfile;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Utility.AlertHelper;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Utility.FileReadWrite;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;

public class CadetMedicalController {
    private static final String BASE = "/cse213/simulatingoperationsofbangladeshmilitaryacademy/";

    @FXML
    private TextArea complaintTA;
    @FXML
    private TextArea historyTA;

    private Cadet cadet;
    private ArrayList<MedicalProfile> allProfiles = new ArrayList<>();
    private MedicalProfile myProfile;

    @FXML
    public void initialize() {
        // the cadet only reads this box
        historyTA.setEditable(false);
    }

    // called by the dashboard (topic g)
    public void initData(Cadet cadet) {
        this.cadet = cadet;
        allProfiles = FileReadWrite.readAllObjects(FileReadWrite.MEDICAL_FILE_PATH);

        // find this cadet's profile
        for (MedicalProfile p : allProfiles) {
            if (p.getCadetId().equals(cadet.getCadetId())) {
                myProfile = p;
            }
        }
    }

    @FXML
    void viewMedicalStatusButtonOnAction(ActionEvent event) {
        if (myProfile == null) {
            AlertHelper.showError("No medical profile found");
            return;
        }
        historyTA.setText("Fitness: " + myProfile.getFitnessStatus()
                + "\nAllergies: " + myProfile.getAllergies()
                + "\nExam History: " + myProfile.getExamHistory()
                + "\nLast Symptoms: " + myProfile.getLastSymptoms());
    }

    @FXML
    void submitSickReportButtonOnAction(ActionEvent event) {
        String complaint = complaintTA.getText().trim();

        if (complaint.isEmpty()) {
            AlertHelper.showError("Please write your complaint");
            return;
        }
        if (myProfile == null) {
            AlertHelper.showError("No medical profile found");
            return;
        }

        myProfile.updateSickReport(complaint);
        // myProfile is the same object as in allProfiles, so save the whole list
        FileReadWrite.writeAllObjects(FileReadWrite.MEDICAL_FILE_PATH, allProfiles);

        complaintTA.clear();
        viewMedicalStatusButtonOnAction(event);
        AlertHelper.showInfo("Sick report submitted");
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