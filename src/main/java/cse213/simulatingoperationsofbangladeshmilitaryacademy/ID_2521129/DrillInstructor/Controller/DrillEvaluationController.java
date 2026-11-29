package cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.DrillInstructor.Controller;

import cse213.simulatingoperationsofbangladeshmilitaryacademy.Common.Model.Users;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Cadet.Model.Cadet;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.DrillInstructor.Model.DrillInstructor;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser.DrillEvaluation;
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

public class DrillEvaluationController {
    private static final String BASE = "/cse213/simulatingoperationsofbangladeshmilitaryacademy/";

    @FXML
    private TextField formationTF;
    @FXML
    private TextField marchingTF;
    @FXML
    private TextField comandResponseTF;
    @FXML
    private TextField turnoutTF;
    @FXML
    private TextField cadetIDTF;
    @FXML
    private ComboBox<String> platoonCB;
    @FXML
    private DatePicker evaluationDateDP;
    @FXML
    private TableView<DrillEvaluation> evaluationTV;
    @FXML
    private TableColumn<DrillEvaluation, String> idTC;
    @FXML
    private TableColumn<DrillEvaluation, LocalDate> dateTC;
    @FXML
    private TableColumn<DrillEvaluation, Double> totalTC;

    private DrillInstructor instructor;

    @FXML
    public void initialize() {
        platoonCB.getItems().addAll("Alpha", "Bravo");
        idTC.setCellValueFactory(new PropertyValueFactory<>("cadetId"));
        dateTC.setCellValueFactory(new PropertyValueFactory<>("date"));
        totalTC.setCellValueFactory(new PropertyValueFactory<>("totalScore"));
    }

    // called by the dashboard (topic g)
    public void initData(DrillInstructor instructor) {
        this.instructor = instructor;
        platoonCB.setValue(instructor.getPlatoon());
        loadTable();
    }

    private void loadTable() {
        ArrayList<DrillEvaluation> all = FileReadWrite.readAllObjects(FileReadWrite.DRILL_FILE_PATH);
        evaluationTV.setItems(FXCollections.observableArrayList(all));
    }

    // reads a score between 0 and 25, or returns -1 if it is invalid
    private double readScore(TextField field) {
        try {
            double value = Double.parseDouble(field.getText().trim());
            if (value < 0 || value > 25) {
                return -1;
            }
            return value;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    @FXML
    void calculateandSubmitButtonOnAction(ActionEvent event) {
        String cadetId = cadetIDTF.getText().trim();
        String platoon = platoonCB.getValue();
        LocalDate date = evaluationDateDP.getValue();

        if (cadetId.isEmpty() || platoon == null || date == null) {
            AlertHelper.showError("Please fill in cadet ID, platoon and date");
            return;
        }
        if (date.isAfter(LocalDate.now())) {
            AlertHelper.showError("Evaluation date cannot be in the future");
            return;
        }

        double formation = readScore(formationTF);
        double marching = readScore(marchingTF);
        double command = readScore(comandResponseTF);
        double turnout = readScore(turnoutTF);
        if (formation < 0 || marching < 0 || command < 0 || turnout < 0) {
            AlertHelper.showError("Each score must be a number from 0 to 25");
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

        // one evaluation per cadet per date
        ArrayList<DrillEvaluation> all = FileReadWrite.readAllObjects(FileReadWrite.DRILL_FILE_PATH);
        for (DrillEvaluation e : all) {
            if (e.getCadetId().equals(cadetId) && e.getDate().equals(date)) {
                AlertHelper.showError("This cadet already has an evaluation on " + date);
                return;
            }
        }

        DrillEvaluation evaluation = new DrillEvaluation("DE" + (all.size() + 1), cadetId, date,
                formation, marching, command, turnout);
        FileReadWrite.appendObject(FileReadWrite.DRILL_FILE_PATH, evaluation);

        AlertHelper.showInfo("Total: " + evaluation.getTotalScore()
                + (evaluation.isPassed() ? " (Passed)" : " (Failed)"));
        loadTable();
        formationTF.clear();
        marchingTF.clear();
        comandResponseTF.clear();
        turnoutTF.clear();
        cadetIDTF.clear();
        evaluationDateDP.setValue(null);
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