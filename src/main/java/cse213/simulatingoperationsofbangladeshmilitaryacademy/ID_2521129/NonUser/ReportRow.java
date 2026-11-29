package cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser;

public class ReportRow {
    private String category;
    private String avgScore;
    private String passRate;

    public ReportRow(String category, String avgScore, String passRate) {
        this.category = category;
        this.avgScore = avgScore;
        this.passRate = passRate;
    }

    public String getCategory() { return category; }
    public String getAvgScore() { return avgScore; }
    public String getPassRate() { return passRate; }
}