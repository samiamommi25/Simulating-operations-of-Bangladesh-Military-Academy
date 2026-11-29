package cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Cadet.Controller;

import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Cadet.Model.Cadet;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

public class CadetDashboardController {
    private static final String BASE = "/cse213/simulatingoperationsofbangladeshmilitaryacademy/";
    private static final String CADET_FOLDER = BASE + "ID_2521129/Cadet/";

    @FXML
    private Label welcomLable;

    private Cadet cadet;

    public void initData(Cadet cadet) {
        this.cadet = cadet;
        welcomLable.setText("Welcome Back, " + cadet.getName());
    }

    @FXML
    void applyLeaveButtonOnAction(ActionEvent event) {
        openScreen(CADET_FOLDER + "CadetApplyLeave.fxml", event);
    }

    @FXML
    void trainingButtonOnAction(ActionEvent event) {
        openScreen(CADET_FOLDER + "CadetTrainingSchedule.fxml", event);
    }

    @FXML
    void academicResultButtonOnAction(ActionEvent event) {
        openScreen(CADET_FOLDER + "CadetAcademicResults.fxml", event);
    }

    @FXML
    void pftScoresButtonOnAction(ActionEvent event) {
        openScreen(CADET_FOLDER + "CadetPftScores.fxml", event);
    }

    @FXML
    void kitRequestButtonOnAction(ActionEvent event) {
        openScreen(CADET_FOLDER + "CadetKitRequest.fxml", event);
    }

    @FXML
    void cadetMedicalButtonOnAction(ActionEvent event) {
        openScreen(CADET_FOLDER + "CadetMedical.fxml", event);
    }

    @FXML
    void cadetDisciplinaryButtonOnAction(ActionEvent event) {
        openScreen(CADET_FOLDER + "CadetDisciplinary.fxml", event);
    }

    @FXML
    void cadetProfileButtonOnAction(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(
                    CADET_FOLDER + "CadetProfileView.fxml"));
            Parent root = loader.load();
            CadetProfileController controller = loader.getController();
            controller.initData(cadet);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void logOutButtonOnAction(ActionEvent event) {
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