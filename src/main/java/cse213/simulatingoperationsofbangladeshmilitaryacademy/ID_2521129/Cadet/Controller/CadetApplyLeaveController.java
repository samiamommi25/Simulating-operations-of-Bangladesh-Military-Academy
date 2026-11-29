package cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Cadet.Controller;

import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Cadet.Model.Cadet;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser.LeaveApplication;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Utility.AlertHelper;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Utility.FileReadWrite;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class CadetApplyLeaveController {
    private static final String BASE = "/cse213/simulatingoperationsofbangladeshmilitaryacademy/";

    @FXML
    private ComboBox<String> leaveTypeCB;
    @FXML
    private DatePicker startDateDP;
    @FXML
    private DatePicker endDateDP;
    @FXML
    private TextArea reasonTA;

    private Cadet cadet;

    @FXML
    public void initialize() {
        leaveTypeCB.getItems().addAll("Casual", "Sick", "Festival");
    }

    // called by the dashboard (topic g)
    public void initData(Cadet cadet) {
        this.cadet = cadet;
    }

    @FXML
    void submitAppicationButtonOnAction(ActionEvent event) {
        String leaveType = leaveTypeCB.getValue();
        LocalDate startDate = startDateDP.getValue();
        LocalDate endDate = endDateDP.getValue();
        String reason = reasonTA.getText().trim();

        // required fields
        if (leaveType == null || startDate == null || endDate == null || reason.isEmpty()) {
            AlertHelper.showError("Please fill in all fields");
            return;
        }

        // date rules
        if (startDate.isBefore(LocalDate.now())) {
            AlertHelper.showError("Start date cannot be in the past");
            return;
        }
        if (endDate.isBefore(startDate)) {
            AlertHelper.showError("End date cannot be before the start date");
            return;
        }

        // make a new id from the number of saved applications
        ArrayList<LeaveApplication> all = FileReadWrite.readAllObjects(FileReadWrite.LEAVE_FILE_PATH);
        String applicationId = "LV" + (all.size() + 1);

        LeaveApplication leave = new LeaveApplication(applicationId, cadet.getCadetId(),
                leaveType, startDate, endDate, reason);

        if (leave.submit()) {
            FileReadWrite.appendObject(FileReadWrite.LEAVE_FILE_PATH, leave);
            AlertHelper.showInfo("Leave application submitted. Status: " + leave.getStatus());
            clearForm();
        } else {
            AlertHelper.showError("Invalid dates");
        }
    }

    private void clearForm() {
        leaveTypeCB.setValue(null);
        startDateDP.setValue(null);
        endDateDP.setValue(null);
        reasonTA.clear();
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