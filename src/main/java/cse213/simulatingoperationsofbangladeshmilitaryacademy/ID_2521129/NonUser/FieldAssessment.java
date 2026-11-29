package cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser;

import java.io.Serializable;
import java.time.LocalDate;

public class FieldAssessment implements Serializable {
    private String assessmentId;
    private String cadetId;
    private String exerciseType;
    private LocalDate date;
    private double score;
    private String remarks;

    public FieldAssessment(String assessmentId, String cadetId, String exerciseType,
                           LocalDate date, double score, String remarks) {
        this.assessmentId = assessmentId;
        this.cadetId = cadetId;
        this.exerciseType = exerciseType;
        this.date = date;
        this.score = score;
        this.remarks = remarks;
    }

    public boolean isDuplicate(String cadetId, String exerciseType, LocalDate date) {
        return this.cadetId.equals(cadetId)
                && this.exerciseType.equals(exerciseType)
                && this.date.equals(date);
    }

    public String getAssessmentId() {
        return assessmentId;
    }

    public String getCadetId() {
        return cadetId;
    }

    public String getExerciseType() {
        return exerciseType;
    }

    public LocalDate getDate() {
        return date;
    }

    public double getScore() {
        return score;
    }

    public String getRemarks() {
        return remarks;
    }
}