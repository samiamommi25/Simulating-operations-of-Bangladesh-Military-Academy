package cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.DrillInstructor.Controller;

import cse213.simulatingoperationsofbangladeshmilitaryacademy.Common.Model.Users;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Cadet.Model.Cadet;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.DrillInstructor.Model.DrillInstructor;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser.FieldAssessment;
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

public class FieldAssessmentController {
    private static final String BASE = "/cse213/simulatingoperationsofbangladeshmilitaryacademy/";

    @FXML
    private TextField cadetIdTF;
    @FXML
    private TextField navigationaccuracyTF;
    @FXML
    private TextField teamworkTF;
    @FXML
    private TextField decisionMakingTF;
    @FXML
    private TextField completionTimeTF;
    @FXML
    private ComboBox<String> platoonCB;
    @FXML
    private ComboBox<String> exerciseTypeCB;
    @FXML
    private DatePicker dateDP;
    @FXML
    private TextArea remarksTA;
    @FXML
    private TableView<FieldAssessment> assesmentTV;
    @FXML
    private TableColumn<FieldAssessment, String> cadeIdTC;
    @FXML
    private TableColumn<FieldAssessment, String> exerciseTC;
    @FXML
    private TableColumn<FieldAssessment, LocalDate> dateTC;
    @FXML
    private TableColumn<FieldAssessment, Double> scoreTC;

    private DrillInstructor instructor;

    @FXML
    public void initialize() {
        platoonCB.getItems().addAll("Alpha", "Bravo");
        exerciseTypeCB.getItems().addAll("Navigation", "Patrol", "Night Exercise", "Camp");

        cadeIdTC.setCellValueFactory(new PropertyValueFactory<>("cadetId"));
        exerciseTC.setCellValueFactory(new PropertyValueFactory<>("exerciseType"));
        dateTC.setCellValueFactory(new PropertyValueFactory<>("date"));
        scoreTC.setCellValueFactory(new PropertyValueFactory<>("score"));
    }

    // called by the dashboard (topic g)
    public void initData(DrillInstructor instructor) {
        this.instructor = instructor;
        platoonCB.setValue(instructor.getPlatoon());
        loadTable();
    }

    private void loadTable() {
        ArrayList<FieldAssessment> all = FileReadWrite.readAllObjects(FileReadWrite.FIELD_FILE_PATH);
        assesmentTV.setItems(FXCollections.observableArrayList(all));
    }

    // reads a number from 0 to 100, or returns -1 if it is invalid
    private double readScore(TextField field) {
        try {
            double value = Double.parseDouble(field.getText().trim());
            if (value < 0 || value > 100) {
                return -1;
            }
            return value;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    @FXML
    public void calculateButtonOn(ActionEvent actionEvent) {
        String cadetId = cadetIdTF.getText().trim();
        String platoon = platoonCB.getValue();
        String exerciseType = exerciseTypeCB.getValue();
        LocalDate date = dateDP.getValue();
        String remarks = remarksTA.getText().trim();

        if (cadetId.isEmpty() || platoon == null || exerciseType == null || date == null) {
            AlertHelper.showError("Please fill in cadet ID, platoon, exercise type and date");
            return;
        }
        if (date.isAfter(LocalDate.now())) {
            AlertHelper.showError("Date cannot be in the future");
            return;
        }

        double navigation = readScore(navigationaccuracyTF);
        double teamwork = readScore(teamworkTF);
        double decision = readScore(decisionMakingTF);
        if (navigation < 0 || teamwork < 0 || decision < 0) {
            AlertHelper.showError("Each score must be a number from 0 to 100");
            return;
        }

        double completionTime;
        try {
            completionTime = Double.parseDouble(completionTimeTF.getText().trim());
        } catch (NumberFormatException e) {
            AlertHelper.showError("Completion time must be a number");
            return;
        }
        if (completionTime <= 0) {
            AlertHelper.showError("Completion time must be more than 0");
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

        // duplicate check uses the method of the model class
        ArrayList<FieldAssessment> all = FileReadWrite.readAllObjects(FileReadWrite.FIELD_FILE_PATH);
        for (FieldAssessment f : all) {
            if (f.isDuplicate(cadetId, exerciseType, date)) {
                AlertHelper.showError("This cadet already has this exercise on " + date);
                return;
            }
        }

        // score is the average of the three scores
        double score = (navigation + teamwork + decision) / 3;

        // completion time has no field in the class, so it is added to the remarks
        String fullRemarks = remarks + " (Completion time: " + completionTime + " min)";

        FieldAssessment assessment = new FieldAssessment("FA" + (all.size() + 1), cadetId,
                exerciseType, date, score, fullRemarks);
        FileReadWrite.appendObject(FileReadWrite.FIELD_FILE_PATH, assessment);

        AlertHelper.showInfo(String.format("Score: %.2f", score));
        loadTable();
        cadetIdTF.clear();
        navigationaccuracyTF.clear();
        teamworkTF.clear();
        decisionMakingTF.clear();
        completionTimeTF.clear();
        remarksTA.clear();
        exerciseTypeCB.setValue(null);
        dateDP.setValue(null);
    }

    @FXML
    public void backButtonOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(
                    BASE + "ID_2521129/DrillInstructor/DrillInstructorDashboard.fxml"));
            Parent root = loader.load();
            DrillInstructorDashboardController controller = loader.getController();
            controller.initData(instructor);

            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}