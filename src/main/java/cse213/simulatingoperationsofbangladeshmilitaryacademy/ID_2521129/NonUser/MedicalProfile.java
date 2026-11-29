package cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser;

import java.io.Serializable;

public class MedicalProfile implements Serializable {
    private String cadetId;
    private String fitnessStatus;
    private String allergies;
    private String lastSymptoms;
    private String examHistory;

    public MedicalProfile(String cadetId, String fitnessStatus, String allergies,
                          String lastSymptoms, String examHistory) {
        this.cadetId = cadetId;
        this.fitnessStatus = fitnessStatus;
        this.allergies = allergies;
        this.lastSymptoms = lastSymptoms;
        this.examHistory = examHistory;
    }

    public void updateSickReport(String symptoms) {
        this.lastSymptoms = symptoms;
    }

    public String getCadetId() {
        return cadetId;
    }

    public String getFitnessStatus() {
        return fitnessStatus;
    }

    public String getAllergies() {
        return allergies;
    }

    public String getLastSymptoms() {
        return lastSymptoms;
    }

    public String getExamHistory() {
        return examHistory;
    }
}