package cse213.simulatingoperationsofbangladeshmilitaryacademy.srobona.MedicalOfficer.Controller;

import cse213.simulatingoperationsofbangladeshmilitaryacademy.srobona.Storage.MedicalRecordFileHand;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class MedicalProfileRecordViewController
{
    @javafx.fxml.FXML
    private TextField cadetIdField;
    @javafx.fxml.FXML
    private TableView<MedicalProfileRecordViewController> tableviewID;
    @javafx.fxml.FXML
    private Button clearOnAction;
    @javafx.fxml.FXML
    private TableColumn<MedicalProfileRecordViewController, String> nameTC;
    @javafx.fxml.FXML
    private TableColumn<MedicalProfileRecordViewController, String> IDTC;
    @javafx.fxml.FXML
    private TextField cadetNameFieldID;
    @javafx.fxml.FXML
    private Button addProfileOnAction;
    @javafx.fxml.FXML
    private TextField allergiesField;
    @javafx.fxml.FXML
    private Button updateProfileOnAction;
    @javafx.fxml.FXML
    private TextField healthNotesID;
    @javafx.fxml.FXML
    private TableColumn<MedicalProfileRecordViewController, String> allergiesTC;
    @javafx.fxml.FXML
    private TableColumn<MedicalProfileRecordViewController, String> statusTC;
    @javafx.fxml.FXML
    private TableColumn<MedicalProfileRecordViewController, String> medicalHistoryTC;
    @javafx.fxml.FXML
    private TextField medicalHistory;

    private final MedicalRecordFileHand fileHandler =
            new MedicalRecordFileHand();

    @javafx.fxml.FXML
    public void initialize() {
        IDTC.setCellValueFactory(new PropertyValueFactory<>("cadetId"));

        nameTC.setCellValueFactory(new PropertyValueFactory<>("cadetName"));

        medicalHistoryTC.setCellValueFactory(new PropertyValueFactory<>("medicalHistory"));

        allergiesTC.setCellValueFactory(new PropertyValueFactory<>("allergies"));

        statusTC.setCellValueFactory(new PropertyValueFactory<>("currentStatus"));
    }}