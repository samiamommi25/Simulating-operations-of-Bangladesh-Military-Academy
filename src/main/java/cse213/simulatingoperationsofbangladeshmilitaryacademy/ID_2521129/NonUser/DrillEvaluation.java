package cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser;

import java.io.Serializable;
import java.time.LocalDate;

public class DrillEvaluation implements Serializable {
    private String evaluationId;
    private String cadetId;
    private LocalDate date;
    private double formationScore;
    private double marchingScore;
    private double commandResponseScore;
    private double turnoutScore;
    private double totalScore;

    public DrillEvaluation(String evaluationId, String cadetId, LocalDate date,
                           double formationScore, double marchingScore,
                           double commandResponseScore, double turnoutScore) {
        this.evaluationId = evaluationId;
        this.cadetId = cadetId;
        this.date = date;
        this.formationScore = formationScore;
        this.marchingScore = marchingScore;
        this.commandResponseScore = commandResponseScore;
        this.turnoutScore = turnoutScore;
        this.totalScore = calculateTotal();
    }

    public double calculateTotal() {
        totalScore = formationScore + marchingScore + commandResponseScore + turnoutScore;
        return totalScore;
    }

    // placeholder pass rule: total must be at least 50 (4 scores, each out of 25)
    public boolean isPassed() {
        return totalScore >= 50;
    }

    public String getEvaluationId() { return evaluationId; }
    public String getCadetId() { return cadetId; }
    public LocalDate getDate() { return date; }
    public double getFormationScore() { return formationScore; }
    public double getMarchingScore() { return marchingScore; }
    public double getCommandResponseScore() { return commandResponseScore; }
    public double getTurnoutScore() { return turnoutScore; }
    public double getTotalScore() { return totalScore; }
}