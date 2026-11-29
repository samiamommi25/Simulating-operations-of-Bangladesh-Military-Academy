package cse213.simulatingoperationsofbangladeshmilitaryacademy.srobona.MedicalOfficer.Controller;

import javafx.event.ActionEvent;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.time.LocalDate;

public class MedicalExaminationViewController
{
    @javafx.fxml.FXML
    private TextField cadetIdField;
    @javafx.fxml.FXML
    private DatePicker examinationDatePicker;
    @javafx.fxml.FXML
    private TextField findingsArea;
    @javafx.fxml.FXML
    private TextField fitnessAssessmentArea;
    @javafx.fxml.FXML
    private Label messageLabel;

    @javafx.fxml.FXML
    public void initialize() {
        examinationDatePicker.setValue(LocalDate.now());
        messageLabel.setText("");

    }

    @javafx.fxml.FXML
    public void handleClear(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleSaveExamination(ActionEvent actionEvent) {
    }
}