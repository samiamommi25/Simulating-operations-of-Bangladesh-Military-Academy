package cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser;

import java.io.Serializable;
import java.time.LocalDate;

public class TrainingSession implements Serializable {
    private String sessionId;
    private String platoon;
    private LocalDate date;
    private String time;
    private String activityType;
    private String location;
    private String instructorName;

    public TrainingSession(String sessionId, String platoon, LocalDate date, String time,
                           String activityType, String location, String instructorName) {
        this.sessionId = sessionId;
        this.platoon = platoon;
        this.date = date;
        this.time = time;
        this.activityType = activityType;
        this.location = location;
        this.instructorName = instructorName;
    }

    public String getActivityDetails() {
        return activityType + " at " + location + " on " + date + " " + time
                + " (Instructor: " + instructorName + ")";
    }

    public String getSessionId() {
        return sessionId;
    }

    public String getPlatoon() {
        return platoon;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public String getActivityType() {
        return activityType;
    }

    public String getLocation() {
        return location;
    }

    public String getInstructorName() {
        return instructorName;
    }
}