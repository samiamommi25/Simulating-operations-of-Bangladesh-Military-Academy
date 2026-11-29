package cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser;

import java.io.Serializable;

public class RangeQualification implements Serializable {
    private String qualificationId;
    private String cadetId;
    private String weaponType;
    private int targetHits;
    private boolean safetyCompliance;
    private String qualificationStatus;

    public RangeQualification(String qualificationId, String cadetId, String weaponType,
                              int targetHits, boolean safetyCompliance) {
        this.qualificationId = qualificationId;
        this.cadetId = cadetId;
        this.weaponType = weaponType;
        this.targetHits = targetHits;
        this.safetyCompliance = safetyCompliance;
        this.qualificationStatus = evaluateQualification();
    }

    public String evaluateQualification() {
        if (!safetyCompliance) {
            return "Disqualified";
        }
        if (targetHits >= 25) {
            return "Qualified";
        }
        return "Not Qualified";
    }

    public String getQualificationId() {
        return qualificationId;
    }

    public String getCadetId() {
        return cadetId;
    }

    public String getWeaponType() {
        return weaponType;
    }

    public int getTargetHits() {
        return targetHits;
    }

    public boolean isSafetyCompliance() {
        return safetyCompliance;
    }

    public String getQualificationStatus() {
        return qualificationStatus;
    }
}