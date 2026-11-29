package cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser;

import java.io.Serializable;
import java.time.LocalDate;

public class LeaveApplication implements Serializable {
    private String applicationId;
    private String cadetId;
    private String leaveType;
    private LocalDate startDate;
    private LocalDate endDate;
    private String reason;
    private String status;

    public LeaveApplication(String applicationId, String cadetId, String leaveType,
                            LocalDate startDate, LocalDate endDate, String reason) {
        this.applicationId = applicationId;
        this.cadetId = cadetId;
        this.leaveType = leaveType;
        this.startDate = startDate;
        this.endDate = endDate;
        this.reason = reason;
        this.status = "Not Submitted";
    }

    public boolean validateDates() {
        if (startDate == null || endDate == null) {
            return false;
        }
        return !endDate.isBefore(startDate);
    }

    public boolean submit() {
        if (validateDates()) {
            status = "Pending";
            return true;
        }
        return false;
    }

    public String getApplicationId() {
        return applicationId;
    }

    public String getCadetId() {
        return cadetId;
    }

    public String getLeaveType() {
        return leaveType;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public String getReason() {
        return reason;
    }

    public String getStatus() {
        return status;
    }
}