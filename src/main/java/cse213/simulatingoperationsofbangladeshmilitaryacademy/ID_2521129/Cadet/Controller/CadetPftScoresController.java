package cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Cadet.Controller;

import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Cadet.Model.Cadet;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser.PFTScore;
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

public class CadetPftScoresController {
    private static final String BASE = "/cse213/simulatingoperationsofbangladeshmilitaryacademy/";

    @FXML
    private ComboBox<String> assesmentPeriodCB;
    @FXML
    private TableView<PFTScore> pftTV;
    @FXML
    private TableColumn<PFTScore, String> termTC;
    @FXML
    private TableColumn<PFTScore, Integer> pushUpTC;
    @FXML
    private TableColumn<PFTScore, Integer> sitUpsTC;
    @FXML
    private TableColumn<PFTScore, Double> runTC;
    @FXML
    private TableColumn<PFTScore, String> statusTC;
    @FXML
    private Label summaryLable;
    @FXML
    private Label statusLable;

    private Cadet cadet;
    private ArrayList<PFTScore> myScores = new ArrayList<>();

    @FXML
    public void initialize() {
        termTC.setCellValueFactory(new PropertyValueFactory<>("term"));
        pushUpTC.setCellValueFactory(new PropertyValueFactory<>("pushUps"));
        sitUpsTC.setCellValueFactory(new PropertyValueFactory<>("sitUps"));
        runTC.setCellValueFactory(new PropertyValueFactory<>("runTime"));
        statusTC.setCellValueFactory(new PropertyValueFactory<>("status"));
    }

    // called by the dashboard (topic g)
    public void initData(Cadet cadet) {
        this.cadet = cadet;

        // keep only this cadet's scores
        ArrayList<PFTScore> all = FileReadWrite.readAllObjects(FileReadWrite.PFT_FILE_PATH);
        for (PFTScore s : all) {
            if (s.getCadetId().equals(cadet.getCadetId())) {
                myScores.add(s);
            }
        }

        // fill the period list without repeating a term
        assesmentPeriodCB.getItems().add("All");
        for (PFTScore s : myScores) {
            if (!assesmentPeriodCB.getItems().contains(s.getTerm())) {
                assesmentPeriodCB.getItems().add(s.getTerm());
            }
        }
    }

    @FXML
    void loadPFTscoresButtonOAction(ActionEvent event) {
        String period = assesmentPeriodCB.getValue();
        if (period == null) {
            AlertHelper.showError("Please select an assessment period");
            return;
        }

        ArrayList<PFTScore> shown = new ArrayList<>();
        int passed = 0;
        for (PFTScore s : myScores) {
            if (period.equals("All") || s.getTerm().equals(period)) {
                shown.add(s);
                if (s.isPassed()) {
                    passed++;
                }
            }
        }

        pftTV.setItems(FXCollections.observableArrayList(shown));

        if (shown.isEmpty()) {
            summaryLable.setText("No PFT scores found");
            statusLable.setText("");
        } else {
            summaryLable.setText("Passed " + passed + " of " + shown.size() + " tests");
            statusLable.setText(passed == shown.size() ? "" : "Some tests failed");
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