package cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Cadet.Controller;

import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Cadet.Model.Cadet;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser.KitRequest;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Utility.AlertHelper;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Utility.FileReadWrite;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;

public class CadetKitRequestController {
    private static final String BASE = "/cse213/simulatingoperationsofbangladeshmilitaryacademy/";

    @FXML
    private ComboBox<String> uniformItemsCB;
    @FXML
    private TextField quantityTF;

    private Cadet cadet;

    @FXML
    public void initialize() {
        uniformItemsCB.getItems().addAll("Combat Uniform", "Parade Uniform", "Boots", "Cap", "Belt");
    }

    // called by the dashboard (topic g)
    public void initData(Cadet cadet) {
        this.cadet = cadet;
    }

    @FXML
    void submitRequestButtonOnAction(ActionEvent event) {
        String item = uniformItemsCB.getValue();
        String quantityText = quantityTF.getText().trim();

        // required fields
        if (item == null || quantityText.isEmpty()) {
            AlertHelper.showError("Please select an item and enter a quantity");
            return;
        }

        // quantity must be a whole number
        int quantity;
        try {
            quantity = Integer.parseInt(quantityText);
        } catch (NumberFormatException e) {
            AlertHelper.showError("Quantity must be a whole number");
            return;
        }

        // make a new id from the number of saved requests
        ArrayList<KitRequest> all = FileReadWrite.readAllObjects(FileReadWrite.KIT_FILE_PATH);
        String requestId = "KR" + (all.size() + 1);

        KitRequest request = new KitRequest(requestId, cadet.getCadetId(), item, quantity);

        // quota check from the model class
        if (!request.checkQuotaAndStock()) {
            AlertHelper.showError("Quantity must be between 1 and 5");
            return;
        }

        FileReadWrite.appendObject(FileReadWrite.KIT_FILE_PATH, request);
        AlertHelper.showInfo("Kit request submitted. Status: " + request.getStatus());
        uniformItemsCB.setValue(null);
        quantityTF.clear();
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