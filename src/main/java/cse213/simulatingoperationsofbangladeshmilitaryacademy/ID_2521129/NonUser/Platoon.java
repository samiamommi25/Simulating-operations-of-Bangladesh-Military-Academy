package cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser;

import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Cadet.Model.Cadet;
import cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.Utility.FileReadWrite;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Platoon implements Serializable {
    private String platoonId;
    private String platoonName;
    private String companyName;
    private List<Cadet> cadets;

    public Platoon(String platoonId, String platoonName, String companyName, List<Cadet> cadets) {
        this.platoonId = platoonId;
        this.platoonName = platoonName;
        this.companyName = companyName;
        this.cadets = cadets;
    }

    public List<Cadet> getCadetList() {
        return cadets;
    }

    public double calculatePlatoonAverage() {
        ArrayList<DrillEvaluation> evaluations = FileReadWrite.readAllObjects("drillevaluations.bin");
        double sum = 0;
        int count = 0;

        for (Cadet c : cadets) {
            for (DrillEvaluation e : evaluations) {
                if (e.getCadetId().equals(c.getUserId())) {
                    sum += e.getTotalScore();
                    count++;
                }
            }
        }

        if (count == 0) {
            return 0;
        }
        return sum / count;
    }

    public String getPlatoonId() {
        return platoonId;
    }

    public String getPlatoonName() {
        return platoonName;
    }

    public String getCompanyName() {
        return companyName;
    }
}