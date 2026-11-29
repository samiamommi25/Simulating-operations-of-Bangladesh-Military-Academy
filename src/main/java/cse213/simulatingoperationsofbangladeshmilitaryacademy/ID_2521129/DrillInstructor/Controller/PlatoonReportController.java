package cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.DrillInstructor.Controller;

import cse213.simulatingoperationsofbangladeshmilitaryacademy.Common.Model.Users;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Cadet.Model.Cadet;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.DrillInstructor.Model.DrillInstructor;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser.DrillEvaluation;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser.FieldAssessment;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser.PFTScore;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser.RangeQualification;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser.ReportRow;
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
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class PlatoonReportController {
    private static final String BASE = "/cse213/simulatingoperationsofbangladeshmilitaryacademy/";

    @FXML
    private ComboBox<String> platoonCB;
    @FXML
    private DatePicker fromDP;
    @FXML
    private DatePicker toDP;
    @FXML
    private TextArea reportTA;
    @FXML
    private TableView<ReportRow> reportTV;
    @FXML
    private TableColumn<ReportRow, String> categoryCol;
    @FXML
    private TableColumn<ReportRow, String> avgScoreCol;
    @FXML
    private TableColumn<ReportRow, String> passRateCol;

    private DrillInstructor instructor;

    @FXML
    public void initialize() {
        platoonCB.getItems().addAll("Alpha", "Bravo");

        categoryCol.setCellValueFactory(new PropertyValueFactory<>("category"));
        avgScoreCol.setCellValueFactory(new PropertyValueFactory<>("avgScore"));
        passRateCol.setCellValueFactory(new PropertyValueFactory<>("passRate"));
    }

    // called by the dashboard (topic g)
    public void initData(DrillInstructor instructor) {
        this.instructor = instructor;
        platoonCB.setValue(instructor.getPlatoon());
    }

    // builds one table row from the totals
    private ReportRow makeRow(String category, int count, double sum, int passed) {
        if (count == 0) {
            return new ReportRow(category, "No data", "No data");
        }
        return new ReportRow(category,
                String.format("%.2f", sum / count),
                String.format("%.0f%%", passed * 100.0 / count));
    }

    @FXML
    void generateButtonOnAction(ActionEvent event) {
        String platoon = platoonCB.getValue();
        LocalDate from = fromDP.getValue();
        LocalDate to = toDP.getValue();

        if (platoon == null || from == null || to == null) {
            AlertHelper.showError("Please select a platoon, from date and to date");
            return;
        }
        if (from.isAfter(to)) {
            AlertHelper.showError("From date cannot be after to date");
            return;
        }

        // ids of the cadets in this platoon
        ArrayList<String> ids = new ArrayList<>();
        ArrayList<Users> users = FileReadWrite.readAllObjects(FileReadWrite.USERS_FILE_PATH);
        for (Users u : users) {
            if (u instanceof Cadet) {
                Cadet c = (Cadet) u;
                if (c.getPlatoon().equals(platoon)) {
                    ids.add(c.getCadetId());
                }
            }
        }
        if (ids.isEmpty()) {
            AlertHelper.showError("No cadets found in platoon " + platoon);
            return;
        }

        // 1. drill evaluations (filtered by date)
        ArrayList<DrillEvaluation> drills = FileReadWrite.readAllObjects(FileReadWrite.DRILL_FILE_PATH);
        int count = 0;
        int passed = 0;
        double sum = 0;
        for (DrillEvaluation d : drills) {
            if (ids.contains(d.getCadetId()) && !d.getDate().isBefore(from) && !d.getDate().isAfter(to)) {
                count++;
                sum += d.getTotalScore();
                if (d.isPassed()) {
                    passed++;
                }
            }
        }
        ReportRow drillRow = makeRow("Drill Evaluation", count, sum, passed);

        // 2. field assessments (filtered by date, placeholder pass mark 50)
        ArrayList<FieldAssessment> fields = FileReadWrite.readAllObjects(FileReadWrite.FIELD_FILE_PATH);
        count = 0;
        passed = 0;
        sum = 0;
        for (FieldAssessment f : fields) {
            if (ids.contains(f.getCadetId()) && !f.getDate().isBefore(from) && !f.getDate().isAfter(to)) {
                count++;
                sum += f.getScore();
                if (f.getScore() >= 50) {
                    passed++;
                }
            }
        }
        ReportRow fieldRow = makeRow("Field Assessment", count, sum, passed);

        // 3. range qualifications (no date field, so all records; average is target hits)
        ArrayList<RangeQualification> ranges = FileReadWrite.readAllObjects(FileReadWrite.RANGE_FILE_PATH);
        count = 0;
        passed = 0;
        sum = 0;
        for (RangeQualification r : ranges) {
            if (ids.contains(r.getCadetId())) {
                count++;
                sum += r.getTargetHits();
                if (r.getQualificationStatus().equals("Qualified")) {
                    passed++;
                }
            }
        }
        ReportRow rangeRow = makeRow("Range (avg target hits)", count, sum, passed);

        // 4. PFT scores (no date field, so all records; average is push-ups)
        ArrayList<PFTScore> pfts = FileReadWrite.readAllObjects(FileReadWrite.PFT_FILE_PATH);
        count = 0;
        passed = 0;
        sum = 0;
        for (PFTScore p : pfts) {
            if (ids.contains(p.getCadetId())) {
                count++;
                sum += p.getPushUps();
                if (p.isPassed()) {
                    passed++;
                }
            }
        }
        ReportRow pftRow = makeRow("PFT (avg push-ups)", count, sum, passed);

        ArrayList<ReportRow> rows = new ArrayList<>();
        rows.add(drillRow);
        rows.add(fieldRow);
        rows.add(rangeRow);
        rows.add(pftRow);
        reportTV.setItems(FXCollections.observableArrayList(rows));

        // the summary line comes from the DrillInstructor class
        reportTA.setText(instructor.generatePlatoonReport(platoon, from + " to " + to)
                + "\nCadets in platoon: " + ids.size()
                + "\nDrill and Field results are filtered by the dates."
                + " Range and PFT have no date, so all records are counted.");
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
