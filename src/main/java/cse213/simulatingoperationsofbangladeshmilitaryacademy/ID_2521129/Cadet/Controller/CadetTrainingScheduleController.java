package cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Cadet.Controller;

import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Cadet.Model.Cadet;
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
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class CadetTrainingScheduleController {
    private static final String BASE = "/cse213/simulatingoperationsofbangladeshmilitaryacademy/";

    @FXML
    private TableView<TrainingSession> ScheduleTV;
    @FXML
    private TableColumn<TrainingSession, String> TimeTC;
    @FXML
    private TableColumn<TrainingSession, String> activityTypeTC;
    @FXML
    private TableColumn<TrainingSession, String> locationTC;
    @FXML
    private TableColumn<TrainingSession, String> InstructorTC;
    @FXML
    private TextArea activityDetailsTA;
    @FXML
    private DatePicker datedp;

    private Cadet cadet;

    @FXML
    public void initialize() {
        TimeTC.setCellValueFactory(new PropertyValueFactory<>("time"));
        activityTypeTC.setCellValueFactory(new PropertyValueFactory<>("activityType"));
        locationTC.setCellValueFactory(new PropertyValueFactory<>("location"));
        InstructorTC.setCellValueFactory(new PropertyValueFactory<>("instructorName"));

        activityDetailsTA.setEditable(false);

        // show the details of the selected session
        ScheduleTV.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldSession, newSession) -> {
                    if (newSession == null) {
                        activityDetailsTA.clear();
                    } else {
                        activityDetailsTA.setText(newSession.getActivityDetails());
                    }
                });
    }

    // called by the dashboard (topic g)
    public void initData(Cadet cadet) {
        this.cadet = cadet;
    }

    @FXML
    public void loadTableButtonOnAction(ActionEvent actionEvent) {
        LocalDate date = datedp.getValue();
        if (date == null) {
            AlertHelper.showError("Please select a date");
            return;
        }

        // only this cadet's platoon, on the chosen date
        ArrayList<TrainingSession> all = FileReadWrite.readAllObjects(FileReadWrite.TRAINING_FILE_PATH);
        ArrayList<TrainingSession> shown = new ArrayList<>();
        for (TrainingSession s : all) {
            if (s.getPlatoon().equals(cadet.getPlatoon()) && s.getDate().equals(date)) {
                shown.add(s);
            }
        }

        ScheduleTV.setItems(FXCollections.observableArrayList(shown));
        activityDetailsTA.clear();

        if (shown.isEmpty()) {
            AlertHelper.showInfo("No training sessions on " + date);
        }
    }

    @FXML
    public void backButtonOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(
                    BASE + "ID_2521129/Cadet/CadetDashboardView.fxml"));
            Parent root = loader.load();
            CadetDashboardController controller = loader.getController();
            controller.initData(cadet);

            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}