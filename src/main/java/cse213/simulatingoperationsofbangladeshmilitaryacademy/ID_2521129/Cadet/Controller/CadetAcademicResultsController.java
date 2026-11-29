package cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Cadet.Controller;

import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Cadet.Model.Cadet;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser.AcademicResult;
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
import java.util.ArrayList;

public class CadetAcademicResultsController {
    private static final String BASE = "/cse213/simulatingoperationsofbangladeshmilitaryacademy/";

    @FXML
    private ComboBox<String> ter;
    @FXML
    private TableView<AcademicResult> resultTV;
    @FXML
    private TableColumn<AcademicResult, String> subjectTC;
    @FXML
    private TableColumn<AcademicResult, Double> markTC;
    @FXML
    private TableColumn<AcademicResult, String> gradeTC;
    @FXML
    private Label tremGpaLable;
    @FXML
    private Label cgpaLable;
    @FXML
    private Label statusLable;

    private Cadet cadet;
    private ArrayList<AcademicResult> myResults = new ArrayList<>();

    @FXML
    public void initialize() {
        subjectTC.setCellValueFactory(new PropertyValueFactory<>("courseCode"));
        markTC.setCellValueFactory(new PropertyValueFactory<>("marks"));
        gradeTC.setCellValueFactory(new PropertyValueFactory<>("grade"));
    }

    // called by the dashboard (topic g)
    public void initData(Cadet cadet) {
        this.cadet = cadet;

        // keep only this cadet's published results
        ArrayList<AcademicResult> all = FileReadWrite.readAllObjects(FileReadWrite.RESULTS_FILE_PATH);
        for (AcademicResult r : all) {
            if (r.getCadetId().equals(cadet.getCadetId()) && r.isPublished()) {
                myResults.add(r);
            }
        }

        // fill the term list without repeating a term
        for (AcademicResult r : myResults) {
            if (!ter.getItems().contains(r.getTerm())) {
                ter.getItems().add(r.getTerm());
            }
        }

        // CGPA = average grade point of all published results
        if (myResults.isEmpty()) {
            cgpaLable.setText("CGPA: N/A");
        } else {
            double sum = 0;
            for (AcademicResult r : myResults) {
                sum += r.calculateGPA();
            }
            cgpaLable.setText(String.format("CGPA: %.2f", sum / myResults.size()));
        }
    }

    @FXML
    void viewResultsButtonOnAction(ActionEvent event) {
        String term = ter.getValue();
        if (term == null) {
            AlertHelper.showError("Please select a term");
            return;
        }

        ArrayList<AcademicResult> termResults = new ArrayList<>();
        double sum = 0;
        for (AcademicResult r : myResults) {
            if (r.getTerm().equals(term)) {
                termResults.add(r);
                sum += r.calculateGPA();
            }
        }

        resultTV.setItems(FXCollections.observableArrayList(termResults));

        if (termResults.isEmpty()) {
            tremGpaLable.setText("Term GPA: N/A");
            statusLable.setText("No published results for " + term);
        } else {
            tremGpaLable.setText(String.format("Term GPA: %.2f", sum / termResults.size()));
            statusLable.setText("Results for " + term);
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