package cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser;

import java.io.Serializable;

public class TrainingIndex implements Serializable {
    private String platoon;
    private String term;
    private double drill;
    private double range;
    private double field;
    private double index;

    public TrainingIndex(String platoon, String term, double drill, double range, double field) {
        this.platoon = platoon;
        this.term = term;
        this.drill = drill;
        this.range = range;
        this.field = field;
        this.index = calculateIndex();
    }

    // average of the three scores that have data (0 means no data)
    public double calculateIndex() {
        double sum = 0;
        int count = 0;
        if (drill > 0) {
            sum += drill;
            count++;
        }
        if (range > 0) {
            sum += range;
            count++;
        }
        if (field > 0) {
            sum += field;
            count++;
        }
        if (count == 0) {
            return 0;
        }
        return Math.round(sum / count * 100) / 100.0;
    }

    public String getPlatoon() { return platoon; }
    public String getTerm() { return term; }
    public double getDrill() { return drill; }
    public double getRange() { return range; }
    public double getField() { return field; }
    public double getIndex() { return index; }
}