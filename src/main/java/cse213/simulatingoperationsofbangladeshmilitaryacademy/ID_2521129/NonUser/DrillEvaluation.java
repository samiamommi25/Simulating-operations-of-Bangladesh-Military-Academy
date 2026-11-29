package cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser;

import java.io.Serializable;
import java.time.LocalDate;

public class DrillEvaluation implements Serializable {
    private String evaluationId;
    private String cadetId;
    private LocalDate date;
    private double formationScore;
    private double marchingScore;
    private double totalScore;

    public DrillEvaluation(String evaluationId, String cadetId, LocalDate date,
                           double formationScore, double marchingScore) {
        this.evaluationId = evaluationId;
        this.cadetId = cadetId;
        this.date = date;
        this.formationScore = formationScore;
        this.marchingScore = marchingScore;
        this.totalScore = calculateTotal();
    }

    public double calculateTotal() {
        totalScore = formationScore + marchingScore;
        return totalScore;
    }

    public boolean isPassed() {
        return totalScore >= 50;
    }

    public String getEvaluationId() {
        return evaluationId;
    }

    public String getCadetId() {
        return cadetId;
    }

    public LocalDate getDate() {
        return date;
    }

    public double getFormationScore() {
        return formationScore;
    }

    public double getMarchingScore() {
        return marchingScore;
    }

    public double getTotalScore() {
        return totalScore;
    }
}