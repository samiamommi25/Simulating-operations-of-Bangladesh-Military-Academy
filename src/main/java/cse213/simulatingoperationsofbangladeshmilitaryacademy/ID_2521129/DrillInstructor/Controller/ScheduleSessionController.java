package cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.DrillInstructor.Controller;

import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.DrillInstructor.Model.DrillInstructor;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser.TrainingSession;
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
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class ScheduleSessionController {
    private static final String BASE = "/cse213/simulatingoperationsofbangladeshmilitaryacademy/";

    @FXML
    private ComboBox<String> platoonCB;
    @FXML
    private DatePicker sessionDP;
    @FXML
    private TextField timeTF;
    @FXML
    private ComboBox<String> activityTypeCB;
    @FXML
    private TextField locationTF;
    @FXML
    private TableView<TrainingSession> sessionTV;
    @FXML
    private TableColumn<TrainingSession, String> platoonCol;
    @FXML
    private TableColumn<TrainingSession, LocalDate> dateCol;
    @FXML
    private TableColumn<TrainingSession, String> timeCol;
    @FXML
    private TableColumn<TrainingSession, String> activityCol;
    @FXML
    private TableColumn<TrainingSession, String> locationCol;

    private DrillInstructor instructor;

    @FXML
    public void initialize() {
        platoonCB.getItems().addAll("Alpha", "Bravo");
        activityTypeCB.getItems().addAll("Parade Drill", "Range Practice", "Field Exercise", "Physical Training");

        platoonCol.setCellValueFactory(new PropertyValueFactory<>("platoon"));
        dateCol.setCellValueFactory(new PropertyValueFactory<>("date"));
        timeCol.setCellValueFactory(new PropertyValueFactory<>("time"));
        activityCol.setCellValueFactory(new PropertyValueFactory<>("activityType"));
        locationCol.setCellValueFactory(new PropertyValueFactory<>("location"));
    }

    // called by the dashboard (topic g)
    public void initData(DrillInstructor instructor) {
        this.instructor = instructor;
        platoonCB.setValue(instructor.getPlatoon());
        loadTable();
    }

    private void loadTable() {
        ArrayList<TrainingSession> all = FileReadWrite.readAllObjects(FileReadWrite.TRAINING_FILE_PATH);
        sessionTV.setItems(FXCollections.observableArrayList(all));
    }

    @FXML
    void publishButtonOnAction(ActionEvent event) {
        String platoon = platoonCB.getValue();
        LocalDate date = sessionDP.getValue();
        String time = timeTF.getText().trim();
        String activity = activityTypeCB.getValue();
        String location = locationTF.getText().trim();

        if (platoon == null || date == null || time.isEmpty() || activity == null || location.isEmpty()) {
            AlertHelper.showError("Please fill in all fields");
            return;
        }
        if (date.isBefore(LocalDate.now())) {
            AlertHelper.showError("Session date cannot be in the past");
            return;
        }
        // time must look like 06:00 or 16:30
        if (!time.matches("([01]\\d|2[0-3]):[0-5]\\d")) {
            AlertHelper.showError("Time must be in HH:mm format, for example 06:00");
            return;
        }

        // no two sessions for the same platoon, date and time
        ArrayList<TrainingSession> all = FileReadWrite.readAllObjects(FileReadWrite.TRAINING_FILE_PATH);
        for (TrainingSession s : all) {
            if (s.getPlatoon().equals(platoon) && s.getDate().equals(date) && s.getTime().equals(time)) {
                AlertHelper.showError("This platoon already has a session at " + time + " on " + date);
                return;
            }
        }

        TrainingSession session = new TrainingSession("TS" + (all.size() + 1), platoon, date,
                time, activity, location, instructor.getName());
        FileReadWrite.appendObject(FileReadWrite.TRAINING_FILE_PATH, session);

        AlertHelper.showInfo("Session published for platoon " + platoon);
        loadTable();
        sessionDP.setValue(null);
        timeTF.clear();
        activityTypeCB.setValue(null);
        locationTF.clear();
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