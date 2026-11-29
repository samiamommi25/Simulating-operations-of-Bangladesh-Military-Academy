package cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.DrillInstructor.Controller;

import cse213.simulatingoperationsofbangladeshmilitaryacademy.Common.Model.Users;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Cadet.Model.Cadet;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.DrillInstructor.Model.DrillInstructor;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser.IncidentReport;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Utility.AlertHelper;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Utility.FileReadWrite;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class IncidentReportController {
    private static final String BASE = "/cse213/simulatingoperationsofbangladeshmilitaryacademy/";

    @FXML
    private TextField cadetIdTF;
    @FXML
    private DatePicker incidentDP;
    @FXML
    private ComboBox<String> incidentTypeCB;
    @FXML
    private TextArea descriptionTA;
    @FXML
    private TableView<IncidentReport> incidentTV;
    @FXML
    private TableColumn<IncidentReport, String> cadetIdCol;
    @FXML
    private TableColumn<IncidentReport, String> typeCol;
    @FXML
    private TableColumn<IncidentReport, LocalDate> dateCol;
    @FXML
    private TableColumn<IncidentReport, String> statusCol;

    private DrillInstructor instructor;

    @FXML
    public void initialize() {
        incidentTypeCB.getItems().addAll("Injury", "Equipment Damage", "Misconduct", "Safety Violation");

        cadetIdCol.setCellValueFactory(new PropertyValueFactory<>("cadetId"));
        typeCol.setCellValueFactory(new PropertyValueFactory<>("incidentType"));
        dateCol.setCellValueFactory(new PropertyValueFactory<>("date"));
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
    }

    // called by the dashboard (topic g)
    public void initData(DrillInstructor instructor) {
        this.instructor = instructor;
        loadTable();
    }

    private void loadTable() {
        ArrayList<IncidentReport> all = FileReadWrite.readAllObjects(FileReadWrite.INCIDENT_FILE_PATH);
        incidentTV.setItems(FXCollections.observableArrayList(all));
    }

    @FXML
    void submitButtonOnAction(ActionEvent event) {
        String cadetId = cadetIdTF.getText().trim();
        LocalDate date = incidentDP.getValue();
        String type = incidentTypeCB.getValue();
        String description = descriptionTA.getText().trim();

        if (cadetId.isEmpty() || date == null || type == null || description.isEmpty()) {
            AlertHelper.showError("Please fill in all fields");
            return;
        }
        if (date.isAfter(LocalDate.now())) {
            AlertHelper.showError("Incident date cannot be in the future");
            return;
        }
        if (description.length() < 10) {
            AlertHelper.showError("Description must be at least 10 characters");
            return;
        }

        // the cadet must exist in this instructor's platoon
        ArrayList<Users> users = FileReadWrite.readAllObjects(FileReadWrite.USERS_FILE_PATH);
        boolean found = false;
        for (Users u : users) {
            if (u instanceof Cadet) {
                Cadet c = (Cadet) u;
                if (c.getCadetId().equals(cadetId) && c.getPlatoon().equals(instructor.getPlatoon())) {
                    found = true;
                }
            }
        }
        if (!found) {
            AlertHelper.showError("No cadet " + cadetId + " in platoon " + instructor.getPlatoon());
            return;
        }

        ArrayList<IncidentReport> all = FileReadWrite.readAllObjects(FileReadWrite.INCIDENT_FILE_PATH);
        IncidentReport report = new IncidentReport("IR" + (all.size() + 1), cadetId, date, type, description);
        report.forwardToAdjutant();
        FileReadWrite.appendObject(FileReadWrite.INCIDENT_FILE_PATH, report);

        AlertHelper.showInfo("Incident report submitted. Status: " + report.getStatus());
        loadTable();
        cadetIdTF.clear();
        incidentDP.setValue(null);
        incidentTypeCB.setValue(null);
        descriptionTA.clear();
    }

    @FXML
    void backButtonOnAction(ActionEvent event) {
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