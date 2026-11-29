package cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.DrillInstructor.Controller;

import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.DrillInstructor.Model.DrillInstructor;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

public class DrillInstructorDashboardController {
    private static final String BASE = "/cse213/simulatingoperationsofbangladeshmilitaryacademy/";
    private static final String DS_FOLDER = BASE + "ID_2521129/DrillInstructor/";

    @FXML
    private Label welcomeLabel;

    private DrillInstructor instructor;

    public void initData(DrillInstructor instructor) {
        this.instructor = instructor;
        welcomeLabel.setText("Welcome, " + instructor.getName());
    }

    @FXML
    void drillEvaluationButtonOnAction(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(
                    DS_FOLDER + "DrillEvaluationView.fxml"));
            Parent root = loader.load();
            DrillEvaluationController controller = loader.getController();
            controller.initData(instructor);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    @FXML
    void rangeButtonOnAction(ActionEvent event) {
        openScreen(DS_FOLDER + "RangeQualification.fxml", event);
    }

    @FXML
    void fieldButtonOnAction(ActionEvent event) {
        openScreen(DS_FOLDER + "FieldAssessment.fxml", event);
    }

    @FXML
    void scheduleButtonOnAction(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(
                    DS_FOLDER + "ScheduleSessionView.fxml"));
            Parent root = loader.load();
            ScheduleSessionController controller = loader.getController();
            controller.initData(instructor);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    @FXML
    void remedialButtonOnAction(ActionEvent event) {
        openScreen(DS_FOLDER + "RemedialTraining.fxml", event);
    }

    @FXML
    void incidentButtonOnAction(ActionEvent event) {
        openScreen(DS_FOLDER + "IncidentReport.fxml", event);
    }

    @FXML
    void platoonReportButtonOnAction(ActionEvent event) {
        openScreen(DS_FOLDER + "PlatoonReport.fxml", event);
    }

    @FXML
    void trainingIndexButtonOnAction(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(
                    DS_FOLDER + "TrainingIndexView.fxml"));
            Parent root = loader.load();
            TrainingIndexController controller = loader.getController();
            controller.initData(instructor);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void logoutButtonOnAction(ActionEvent event) {
        openScreen(BASE + "Common/loggingView.fxml", event);
    }

    private void openScreen(String path, ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(path));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}