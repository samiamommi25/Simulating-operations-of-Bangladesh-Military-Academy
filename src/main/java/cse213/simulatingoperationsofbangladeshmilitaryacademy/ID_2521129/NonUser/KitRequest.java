package cse213.simulatingoperationsofbangladeshmilitaryacademy.ID_2521129.NonUser;

import java.io.Serializable;

public class KitRequest implements Serializable {
    private String requestId;
    private String cadetId;
    private String itemName;
    private int quantity;
    private String status;

    public KitRequest(String requestId, String cadetId, String itemName, int quantity) {
        this.requestId = requestId;
        this.cadetId = cadetId;
        this.itemName = itemName;
        this.quantity = quantity;
        this.status = "Pending";
    }

    public boolean checkQuotaAndStock() {
        int quota = 5;
        return quantity >= 1 & quantity <= quota;
    }

    public String getRequestId() {
        return requestId;
    }

    public String getCadetId() {
        return cadetId;
    }

    public String getItemName() {
        return itemName;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getStatus() {
        return status;
    }
}