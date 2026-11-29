package cse213.simulatingoperationsofbangladeshmilitaryacademy.Common.Controller;

import cse213.simulatingoperationsofbangladeshmilitaryacademy.Common.Model.Users;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Cadet.Controller.CadetDashboardController;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Cadet.Model.Cadet;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.DrillInstructor.Controller.DrillInstructorDashboardController;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.DrillInstructor.Model.DrillInstructor;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Utility.AlertHelper;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Utility.FileReadWrite;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;

public class LoginController {
    @FXML
    private TextField userIdTF;
    @FXML
    private PasswordField passwordPF;
    @FXML
    private Label errorLabel;

    @FXML
    void loginButtonOnAction(ActionEvent event) {
        String id = userIdTF.getText().trim();
        String password = passwordPF.getText();

        if (!id.matches("\\d{4}|\\d{7}")) {
            errorLabel.setText("ID must be 4 or 7 digits");
            passwordPF.clear();
            return;
        }
        if (password.length() < 6) {
            errorLabel.setText("Password must be at least 6 characters");
            passwordPF.clear();
            return;
        }
        errorLabel.setText("");

        ArrayList<Users> users = FileReadWrite.readAllObjects(FileReadWrite.USERS_FILE_PATH);
        for (Users user : users) {
            if (user.login(id, password)) {
                openDashboard(user);
                return;
            }
        }

        AlertHelper.showError("Incorrect ID or Password");
        passwordPF.clear();
    }

    private void openDashboard(Users user) {
        String base = "/cse213/simulatingoperationsofbangladeshmilitaryacademy/";
        String path;

        if (user instanceof Cadet) {
            path = base + "ID_2521129/Cadet/CadetDashboardView.fxml";
        } else if (user instanceof DrillInstructor) {
            path = base + "ID_2521129/DrillInstructor/DrillInstructorDashboard.fxml";
        } else {
            AlertHelper.showError("Dashboard for " + user.getRoleName() + " is not available yet");
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(path));
            Parent root = loader.load();

            if (user instanceof Cadet) {
                CadetDashboardController controller = loader.getController();
                controller.initData((Cadet) user);
            } else {
                DrillInstructorDashboardController controller = loader.getController();
                controller.initData((DrillInstructor) user);
            }

            Stage stage = (Stage) userIdTF.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}