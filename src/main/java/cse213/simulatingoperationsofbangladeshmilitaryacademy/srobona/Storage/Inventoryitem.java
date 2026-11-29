package cse213.simulatingoperationsofbangladeshmilitaryacademy.srobona.Storage;


import java.io.Serializable;

    public class Inventoryitem implements Serializable {

        private static final long serialVersionUID = 1L;

        private String itemId;
        private String itemName;
        private int quantity;
        private String location;
        private String status;

        public Inventoryitem(String itemId, String itemName, int quantity,
                             String location, String status) {
            this.itemId = itemId;
            this.itemName = itemName;
            this.quantity = quantity;
            this.location = location;
            this.status = status;
        }

        public String getItemId() {
            return itemId;
        }

        public String getItemName() {
            return itemName;
        }

        public int getQuantity() {
            return quantity;
        }

        public String getLocation() {
            return location;
        }

        public String getStatus() {
            return status;
        }

        public void setItemName(String itemName) {
            this.itemName = itemName;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }

        public void setLocation(String location) {
            this.location = location;
        }

        public void setStatus(String status) {
            this.status = status;
        }
    }

}
