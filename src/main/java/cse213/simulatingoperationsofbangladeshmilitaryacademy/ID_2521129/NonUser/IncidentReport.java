package cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser;

import java.io.Serializable;
import java.time.LocalDate;

public class IncidentReport implements Serializable {
    private String reportId;
    private String cadetId;
    private LocalDate date;
    private String incidentType;
    private String description;
    private String status;

    public IncidentReport(String reportId, String cadetId, LocalDate date,
                          String incidentType, String description) {
        this.reportId = reportId;
        this.cadetId = cadetId;
        this.date = date;
        this.incidentType = incidentType;
        this.description = description;
        this.status = "Reported";
    }

    // sets the status to Forwarded to Adjutant, unless it was already forwarded
    public boolean forwardToAdjutant() {
        if (status.equals("Forwarded to Adjutant")) {
            return false;
        }
        status = "Forwarded to Adjutant";
        return true;
    }

    public String getReportId() { return reportId; }
    public String getCadetId() { return cadetId; }
    public LocalDate getDate() { return date; }
    public String getIncidentType() { return incidentType; }
    public String getDescription() { return description; }
    public String getStatus() { return status; }
}