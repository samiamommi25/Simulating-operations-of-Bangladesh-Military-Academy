package cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Cadet.Controller;

import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Cadet.Model.Cadet;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser.DisciplinaryRecord;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Utility.AlertHelper;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Utility.FileReadWrite;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class CadetDisciplinaryController {
    private static final String BASE = "/cse213/simulatingoperationsofbangladeshmilitaryacademy/";

    @FXML
    private TableView<DisciplinaryRecord> disciplinaryRecordsTV;
    @FXML
    private TableColumn<DisciplinaryRecord, LocalDate> dateTC;
    @FXML
    private TableColumn<DisciplinaryRecord, String> offenseTC;
    @FXML
    private TableColumn<DisciplinaryRecord, String> penaltyTC;
    @FXML
    private TableColumn<DisciplinaryRecord, String> statusTC;
    @FXML
    private TextArea recordDetailTA;
    @FXML
    private TextArea appealJustificationTA;

    private Cadet cadet;
    private ArrayList<DisciplinaryRecord> allRecords = new ArrayList<>();

    @FXML
    public void initialize() {
        dateTC.setCellValueFactory(new PropertyValueFactory<>("date"));
        offenseTC.setCellValueFactory(new PropertyValueFactory<>("recordId"));
        penaltyTC.setCellValueFactory(new PropertyValueFactory<>("actionTaken"));
        statusTC.setCellValueFactory(new PropertyValueFactory<>("appealStatus"));

        // show the details of the selected record
        disciplinaryRecordsTV.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldRecord, newRecord) -> showDetails(newRecord));
    }

    // called by the dashboard (topic g)
    public void initData(Cadet cadet) {
        this.cadet = cadet;
        allRecords = FileReadWrite.readAllObjects(FileReadWrite.DISCIPLINARY_FILE_PATH);

        // show only this cadet's records
        ArrayList<DisciplinaryRecord> mine = new ArrayList<>();
        for (DisciplinaryRecord r : allRecords) {
            if (r.getCadetId().equals(cadet.getCadetId())) {
                mine.add(r);
            }
        }
        disciplinaryRecordsTV.setItems(FXCollections.observableArrayList(mine));
    }

    private void showDetails(DisciplinaryRecord r) {
        if (r == null) {
            recordDetailTA.clear();
            return;
        }
        recordDetailTA.setText("Record ID: " + r.getRecordId()
                + "\nDate: " + r.getDate()
                + "\nAction Taken: " + r.getActionTaken()
                + "\nAppeal Status: " + r.getAppealStatus()
                + "\nAppeal: " + r.getAppealJustification());
    }

    @FXML
    void submitAppealButtonOnAction(ActionEvent event) {
        DisciplinaryRecord selected = disciplinaryRecordsTV.getSelectionModel().getSelectedItem();
        String justification = appealJustificationTA.getText().trim();

        if (selected == null) {
            AlertHelper.showError("Please select a record first");
            return;
        }
        if (justification.isEmpty()) {
            AlertHelper.showError("Please write your appeal justification");
            return;
        }

        if (selected.submitAppeal(justification)) {
            // selected is the same object as in allRecords, so save the whole list
            FileReadWrite.writeAllObjects(FileReadWrite.DISCIPLINARY_FILE_PATH, allRecords);
            disciplinaryRecordsTV.refresh();
            showDetails(selected);
            appealJustificationTA.clear();
            AlertHelper.showInfo("Appeal submitted. Status: " + selected.getAppealStatus());
        } else {
            AlertHelper.showError("An appeal is already pending for this record");
        }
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