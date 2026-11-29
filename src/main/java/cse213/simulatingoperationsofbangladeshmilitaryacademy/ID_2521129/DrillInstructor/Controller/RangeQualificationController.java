package cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.DrillInstructor.Controller;

import cse213.simulatingoperationsofbangladeshmilitaryacademy.Common.Model.Users;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Cadet.Model.Cadet;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.DrillInstructor.Model.DrillInstructor;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser.RangeQualification;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Utility.AlertHelper;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Utility.FileReadWrite;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;

public class RangeQualificationController {
    private static final String BASE = "/cse213/simulatingoperationsofbangladeshmilitaryacademy/";

    @FXML
    private TextField cadeIdTF;
    @FXML
    private ComboBox<String> platoonCB;
    @FXML
    private TextField accuracyScoreTF;
    @FXML
    private TextField targetHitsTF;
    @FXML
    private ComboBox<String> weaponTypeCB;
    @FXML
    private CheckBox safetyComplianceCKB;
    @FXML
    private TableView<RangeQualification> qualificationTV;
    @FXML
    private TableColumn<RangeQualification, String> cadetidTC;
    @FXML
    private TableColumn<RangeQualification, String> weaponTC;

    private DrillInstructor instructor;

    @FXML
    public void initialize() {
        platoonCB.getItems().addAll("Alpha", "Bravo");
        weaponTypeCB.getItems().addAll("Rifle", "Pistol", "Light Machine Gun");

        cadetidTC.setCellValueFactory(new PropertyValueFactory<>("cadetId"));
        weaponTC.setCellValueFactory(new PropertyValueFactory<>("weaponType"));
    }

    // called by the dashboard (topic g)
    public void initData(DrillInstructor instructor) {
        this.instructor = instructor;
        platoonCB.setValue(instructor.getPlatoon());
        loadTable();
    }

    private void loadTable() {
        ArrayList<RangeQualification> all = FileReadWrite.readAllObjects(FileReadWrite.RANGE_FILE_PATH);
        qualificationTV.setItems(FXCollections.observableArrayList(all));
    }

    @FXML
    public void submitQualificationButtonOn(ActionEvent event) {
        String cadetId = cadeIdTF.getText().trim();
        String platoon = platoonCB.getValue();
        String weapon = weaponTypeCB.getValue();
        String hitsText = targetHitsTF.getText().trim();
        String accuracyText = accuracyScoreTF.getText().trim();

        if (cadetId.isEmpty() || platoon == null || weapon == null
                || hitsText.isEmpty() || accuracyText.isEmpty()) {
            AlertHelper.showError("Please fill in all fields");
            return;
        }

        // target hits must be a whole number from 0 to 50
        int hits;
        try {
            hits = Integer.parseInt(hitsText);
        } catch (NumberFormatException e) {
            AlertHelper.showError("Target hits must be a whole number");
            return;
        }
        if (hits < 0 || hits > 50) {
            AlertHelper.showError("Target hits must be from 0 to 50");
            return;
        }

        // accuracy must be a number from 0 to 100
        double accuracy;
        try {
            accuracy = Double.parseDouble(accuracyText);
        } catch (NumberFormatException e) {
            AlertHelper.showError("Accuracy score must be a number");
            return;
        }
        if (accuracy < 0 || accuracy > 100) {
            AlertHelper.showError("Accuracy score must be from 0 to 100");
            return;
        }

        // the cadet must exist and belong to the chosen platoon
        ArrayList<Users> users = FileReadWrite.readAllObjects(FileReadWrite.USERS_FILE_PATH);
        boolean found = false;
        for (Users u : users) {
            if (u instanceof Cadet) {
                Cadet c = (Cadet) u;
                if (c.getCadetId().equals(cadetId) && c.getPlatoon().equals(platoon)) {
                    found = true;
                }
            }
        }
        if (!found) {
            AlertHelper.showError("No cadet " + cadetId + " in platoon " + platoon);
            return;
        }

        // one record per cadet per weapon
        ArrayList<RangeQualification> all = FileReadWrite.readAllObjects(FileReadWrite.RANGE_FILE_PATH);
        for (RangeQualification r : all) {
            if (r.getCadetId().equals(cadetId) && r.getWeaponType().equals(weapon)) {
                AlertHelper.showError("This cadet already has a record for " + weapon);
                return;
            }
        }

        RangeQualification record = new RangeQualification("RQ" + (all.size() + 1), cadetId,
                weapon, hits, safetyComplianceCKB.isSelected());
        FileReadWrite.appendObject(FileReadWrite.RANGE_FILE_PATH, record);

        AlertHelper.showInfo("Result: " + record.getQualificationStatus());
        loadTable();
        cadeIdTF.clear();
        targetHitsTF.clear();
        accuracyScoreTF.clear();
        weaponTypeCB.setValue(null);
        safetyComplianceCKB.setSelected(false);
    }

    @FXML
    public void backButtonOnAction(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(
                    BASE + "ID_2521129/DrillInstructor/DrillInstructorDashboard.fxml"));
            Parent root = loader.load();
            DrillInstructorDashboardController controller = loader.getController();
            controller.initData(instructor);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}