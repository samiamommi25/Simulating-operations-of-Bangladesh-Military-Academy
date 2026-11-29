package cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Utility;

import javafx.scene.control.Alert;

public class AlertHelper {
    private static final Alert ERROR_ALERT = new Alert(Alert.AlertType.ERROR);
    private static final Alert INFO_ALERT = new Alert(Alert.AlertType.INFORMATION);

    public static void showError (String errorText) {
        ERROR_ALERT.setContentText(errorText);
        ERROR_ALERT.showAndWait();
    }

    public static void showInfo (String infoText) {
        INFO_ALERT.setContentText(infoText);
        INFO_ALERT.showAndWait();
    }
}