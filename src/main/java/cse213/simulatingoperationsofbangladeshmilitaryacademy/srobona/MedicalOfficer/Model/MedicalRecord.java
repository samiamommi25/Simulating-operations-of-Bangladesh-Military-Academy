package cse213.simulatingoperationsofbangladeshmilitaryacademy.srobona.MedicalOfficer.Model;

import java.io.Serializable;
import java.time.LocalDate;

public class MedicalRecord implements Serializable {
    private String cadetId;
    private String cadetName;
    private String medicalHistory;
    private String allergies;
    private String healthNotes;
    private String currentStatus;
    private LocalDate lastUpdated;

    public MedicalRecord(String cadetId, String cadetName,
                         String medicalHistory, String allergies,
                         String healthNotes) {
    }

    public MedicalRecord(String cadetId, String cadetName, String medicalHistory, String allergies, String healthNotes, String currentStatus, LocalDate lastUpdated) {
        this.cadetId = cadetId;
        this.cadetName = cadetName;
        this.medicalHistory = medicalHistory;
        this.allergies = allergies;
        this.healthNotes = healthNotes;
        this.currentStatus = currentStatus;
        this.lastUpdated = lastUpdated;
    }

    public String getCadetId() {
        return cadetId;
    }

    public String getCadetName() {
        return cadetName;
    }

    public String getMedicalHistory() {
        return medicalHistory;
    }

    public String getAllergies() {
        return allergies;
    }

    public String getHealthNotes() {
        return healthNotes;
    }

    public String getCurrentStatus() {
        return currentStatus;
    }

    public LocalDate getLastUpdated() {
        return lastUpdated;
    }

    public void setMedicalHistory(String medicalHistory) {
        this.medicalHistory = medicalHistory;
    }

    public void setAllergies(String allergies) {
        this.allergies = allergies;
    }

    public void setHealthNotes(String healthNotes) {
        this.healthNotes = healthNotes;
    }

    public void setCurrentStatus(String currentStatus) {
        this.currentStatus = currentStatus;
    }

    public void setLastUpdated(LocalDate lastUpdated) {
        this.lastUpdated = lastUpdated;
    }
}
