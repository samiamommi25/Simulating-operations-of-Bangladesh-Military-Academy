package cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser;

import java.io.Serializable;
import java.time.LocalDate;

public class DisciplinaryRecord implements Serializable {
    private String recordId;
    private String cadetId;
    private LocalDate date;
    private String actionTaken;
    private String appealJustification;
    private String appealStatus;

    public DisciplinaryRecord(String recordId, String cadetId, LocalDate date, String actionTaken) {
        this.recordId = recordId;
        this.cadetId = cadetId;
        this.date = date;
        this.actionTaken = actionTaken;
        this.appealJustification = "";
        this.appealStatus = "No Appeal";
    }

    public boolean submitAppeal(String justification) {
        if (justification == null || justification.trim().isEmpty()) {
            return false;
        }
        if (appealStatus.equals("Pending")) {
            return false;
        }
        this.appealJustification = justification;
        this.appealStatus = "Pending";
        return true;
    }

    public String getRecordId() {
        return recordId;
    }

    public String getCadetId() {
        return cadetId;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getActionTaken() {
        return actionTaken;
    }

    public String getAppealJustification() {
        return appealJustification;
    }

    public String getAppealStatus() {
        return appealStatus;
    }
}