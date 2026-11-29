module cse213.simulatingoperationsofbangladeshmilitaryacademy {
    requires javafx.controls;
    requires javafx.fxml;


    opens cse213.simulatingoperationsofbangladeshmilitaryacademy to javafx.fxml;
    exports cse213.simulatingoperationsofbangladeshmilitaryacademy;
    exports cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Cadet.Controller;
    opens cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Cadet.Controller to javafx.fxml;
    exports cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.DrillInstructor.Controller;
    opens cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.DrillInstructor.Controller to javafx.fxml;
    exports cse213.simulatingoperationsofbangladeshmilitaryacademy.Common.Controller;
    opens cse213.simulatingoperationsofbangladeshmilitaryacademy.Common.Controller to javafx.fxml;
}