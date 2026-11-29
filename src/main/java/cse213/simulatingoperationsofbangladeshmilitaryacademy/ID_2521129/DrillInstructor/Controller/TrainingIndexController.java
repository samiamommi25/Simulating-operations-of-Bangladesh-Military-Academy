package cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.DrillInstructor.Controller;

import cse213.simulatingoperationsofbangladeshmilitaryacademy.Common.Model.Users;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Cadet.Model.Cadet;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.DrillInstructor.Model.DrillInstructor;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser.DrillEvaluation;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser.FieldAssessment;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser.RangeQualification;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser.TrainingIndex;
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
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class TrainingIndexController {
    private static final String BASE = "/cse213/simulatingoperationsofbangladeshmilitaryacademy/";

    @FXML
    private ComboBox<String> termCB;
    @FXML
    private TableView<TrainingIndex> indexTV;
    @FXML
    private TableColumn<TrainingIndex, String> platoonCol;
    @FXML
    private TableColumn<TrainingIndex, Double> drillCol;
    @FXML
    private TableColumn<TrainingIndex, Double> rangeCol;
    @FXML
    private TableColumn<TrainingIndex, Double> fieldCol;
    @FXML
    private TableColumn<TrainingIndex, Double> indexCol;
    @FXML
    private Label overallLabel;

    private DrillInstructor instructor;
    private ArrayList<TrainingIndex> compiled = new ArrayList<>();

    @FXML
    public void initialize() {
        termCB.getItems().addAll("Term 1", "Term 2");

        platoonCol.setCellValueFactory(new PropertyValueFactory<>("platoon"));
        drillCol.setCellValueFactory(new PropertyValueFactory<>("drill"));
        rangeCol.setCellValueFactory(new PropertyValueFactory<>("range"));
        fieldCol.setCellValueFactory(new PropertyValueFactory<>("field"));
        indexCol.setCellValueFactory(new PropertyValueFactory<>("index"));
    }

    // called by the dashboard (topic g)
    public void initData(DrillInstructor instructor) {
        this.instructor = instructor;
    }

    private double round(double value) {
        return Math.round(value * 100) / 100.0;
    }

    @FXML
    void compileButtonOnAction(ActionEvent event) {
        String term = termCB.getValue();
        if (term == null) {
            AlertHelper.showError("Please select a term");
            return;
        }

        // placeholder dates: Term 1 is January to June, Term 2 is July to December
        int year = LocalDate.now().getYear();
        LocalDate from;
        LocalDate to;
        if (term.equals("Term 1")) {
            from = LocalDate.of(year, 1, 1);
            to = LocalDate.of(year, 6, 30);
        } else {
            from = LocalDate.of(year, 7, 1);
            to = LocalDate.of(year, 12, 31);
        }

        ArrayList<Users> users = FileReadWrite.readAllObjects(FileReadWrite.USERS_FILE_PATH);
        ArrayList<DrillEvaluation> drills = FileReadWrite.readAllObjects(FileReadWrite.DRILL_FILE_PATH);
        ArrayList<FieldAssessment> fields = FileReadWrite.readAllObjects(FileReadWrite.FIELD_FILE_PATH);
        ArrayList<RangeQualification> ranges = FileReadWrite.readAllObjects(FileReadWrite.RANGE_FILE_PATH);

        compiled.clear();
        String[] platoons = {"Alpha", "Bravo"};

        for (String platoon : platoons) {
            // ids of the cadets in this platoon
            ArrayList<String> ids = new ArrayList<>();
            for (Users u : users) {
                if (u instanceof Cadet) {
                    Cadet c = (Cadet) u;
                    if (c.getPlatoon().equals(platoon)) {
                        ids.add(c.getCadetId());
                    }
                }
            }

            // drill: average total score in the term
            double drillSum = 0;
            int drillCount = 0;
            for (DrillEvaluation d : drills) {
                if (ids.contains(d.getCadetId()) && !d.getDate().isBefore(from) && !d.getDate().isAfter(to)) {
                    drillSum += d.getTotalScore();
                    drillCount++;
                }
            }

            // field: average score in the term
            double fieldSum = 0;
            int fieldCount = 0;
            for (FieldAssessment f : fields) {
                if (ids.contains(f.getCadetId()) && !f.getDate().isBefore(from) && !f.getDate().isAfter(to)) {
                    fieldSum += f.getScore();
                    fieldCount++;
                }
            }

            // range: percent qualified (no date in the class, so all records)
            int rangeCount = 0;
            int qualified = 0;
            for (RangeQualification r : ranges) {
                if (ids.contains(r.getCadetId())) {
                    rangeCount++;
                    if (r.getQualificationStatus().equals("Qualified")) {
                        qualified++;
                    }
                }
            }

            double drillAvg = drillCount == 0 ? 0 : round(drillSum / drillCount);
            double fieldAvg = fieldCount == 0 ? 0 : round(fieldSum / fieldCount);
            double rangeAvg = rangeCount == 0 ? 0 : round(qualified * 100.0 / rangeCount);

            compiled.add(new TrainingIndex(platoon, term, drillAvg, rangeAvg, fieldAvg));
        }

        indexTV.setItems(FXCollections.observableArrayList(compiled));

        // overall index = average of the platoon indexes
        double total = 0;
        for (TrainingIndex t : compiled) {
            total += t.getIndex();
        }
        overallLabel.setText(String.format("%.2f", total / compiled.size()));
    }

    @FXML
    void publishButtonOnAction(ActionEvent event) {
        if (compiled.isEmpty()) {
            AlertHelper.showError("Please compile the term index first");
            return;
        }

        String term = compiled.get(0).getTerm();

        // remove an older index of the same term, then add the new one
        ArrayList<TrainingIndex> saved = FileReadWrite.readAllObjects(FileReadWrite.INDEX_FILE_PATH);
        ArrayList<TrainingIndex> keep = new ArrayList<>();
        for (TrainingIndex t : saved) {
            if (!t.getTerm().equals(term)) {
                keep.add(t);
            }
        }
        keep.addAll(compiled);
        FileReadWrite.writeAllObjects(FileReadWrite.INDEX_FILE_PATH, keep);

        AlertHelper.showInfo("Index for " + term + " published to the Commandant");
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