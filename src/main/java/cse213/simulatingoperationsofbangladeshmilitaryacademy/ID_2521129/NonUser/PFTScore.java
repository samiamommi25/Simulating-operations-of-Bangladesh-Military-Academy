package cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser;

import java.io.Serializable;

public class PFTScore implements Serializable {
    private String cadetId;
    private String term;
    private int pushUps;
    private int sitUps;
    private double runTime;
    private String status;

    public PFTScore(String cadetId, String term, int pushUps, int sitUps, double runTime) {
        this.cadetId = cadetId;
        this.term = term;
        this.pushUps = pushUps;
        this.sitUps = sitUps;
        this.runTime = runTime;
        this.status = isPassed() ? "Passed" : "Failed";
    }

    public boolean isPassed() {
        return pushUps >= 30 && sitUps >= 30 && runTime <= 15.0;
    }

    public String getCadetId() {
        return cadetId;
    }

    public String getTerm() {
        return term;
    }

    public int getPushUps() {
        return pushUps;
    }

    public int getSitUps() {
        return sitUps;
    }

    public double getRunTime() {
        return runTime;
    }

    public String getStatus() {
        return status;
    }
}