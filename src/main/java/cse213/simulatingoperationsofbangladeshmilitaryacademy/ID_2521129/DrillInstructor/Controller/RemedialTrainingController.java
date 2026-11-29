package cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.DrillInstructor.Controller;

import cse213.simulatingoperationsofbangladeshmilitaryacademy.Common.Model.Users;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Cadet.Model.Cadet;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.DrillInstructor.Model.DrillInstructor;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser.DrillEvaluation;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser.LowPerformer;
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
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;

public class RemedialTrainingController {
    private static final String BASE = "/cse213/simulatingoperationsofbangladeshmilitaryacademy/";

    @FXML
    private ComboBox<String> platoonCB;
    @FXML
    private TableView<LowPerformer> lowPerformerTV;
    @FXML
    private TableColumn<LowPerformer, String> cadetIdCol;
    @FXML
    private TableColumn<LowPerformer, String> nameCol;
    @FXML
    private TableColumn<LowPerformer, String> avgScoreCol;
    @FXML
    private ComboBox<String> routineCB;
    @FXML
    private TextField durationTF;

    private DrillInstructor instructor;

    @FXML
    public void initialize() {
        platoonCB.getItems().addAll("Alpha", "Bravo");
        routineCB.getItems().addAll("Extra Parade Drill", "Marching Practice", "Formation Practice");

        cadetIdCol.setCellValueFactory(new PropertyValueFactory<>("cadetId"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        avgScoreCol.setCellValueFactory(new PropertyValueFactory<>("avgScore"));
    }

    // called by the dashboard (topic g)
    public void initData(DrillInstructor instructor) {
        this.instructor = instructor;
        platoonCB.setValue(instructor.getPlatoon());
    }

    @FXML
    void identifyButtonOnAction(ActionEvent event) {
        String platoon = platoonCB.getValue();
        if (platoon == null) {
            AlertHelper.showError("Please select a platoon");
            return;
        }

        ArrayList<Users> users = FileReadWrite.readAllObjects(FileReadWrite.USERS_FILE_PATH);
        ArrayList<DrillEvaluation> drills = FileReadWrite.readAllObjects(FileReadWrite.DRILL_FILE_PATH);
        ArrayList<LowPerformer> low = new ArrayList<>();

        for (Users u : users) {
            if (u instanceof Cadet) {
                Cadet c = (Cadet) u;
                if (!c.getPlatoon().equals(platoon)) {
                    continue;
                }

                // average drill total score of this cadet
                double sum = 0;
                int count = 0;
                for (DrillEvaluation d : drills) {
                    if (d.getCadetId().equals(c.getCadetId())) {
                        sum += d.getTotalScore();
                        count++;
                    }
                }

                // placeholder rule: average below 50 is a low performer
                if (count > 0 && sum / count < 50) {
                    low.add(new LowPerformer(c.getCadetId(), c.getName(),
                            String.format("%.2f", sum / count)));
                }
            }
        }

        lowPerformerTV.setItems(FXCollections.observableArrayList(low));
        if (low.isEmpty()) {
            AlertHelper.showInfo("No low performers in platoon " + platoon);
        }
    }

    @FXML
    void assignButtonOnAction(ActionEvent event) {
        LowPerformer selected = lowPerformerTV.getSelectionModel().getSelectedItem();
        String routine = routineCB.getValue();
        String durationText = durationTF.getText().trim();

        if (selected == null) {
            AlertHelper.showError("Please select a cadet from the table");
            return;
        }
        if (routine == null || durationText.isEmpty()) {
            AlertHelper.showError("Please select a routine and enter the duration");
            return;
        }

        int days;
        try {
            days = Integer.parseInt(durationText);
        } catch (NumberFormatException e) {
            AlertHelper.showError("Duration must be a whole number");
            return;
        }
        if (days < 1 || days > 30) {
            AlertHelper.showError("Duration must be from 1 to 30 days");
            return;
        }

        // the method of the model class keeps the latest assignment
        instructor.assignRemedialTraining(selected.getCadetId(), routine);

        // put the updated instructor back into the saved users and rewrite the file
        ArrayList<Users> users = FileReadWrite.readAllObjects(FileReadWrite.USERS_FILE_PATH);
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getUserId().equals(instructor.getUserId())) {
                users.set(i, instructor);
            }
        }
        FileReadWrite.writeAllObjects(FileReadWrite.USERS_FILE_PATH, users);

        AlertHelper.showInfo("Assigned " + routine + " for " + days + " days to " + selected.getName());
        routineCB.setValue(null);
        durationTF.clear();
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