package cse213.simulatingoperationsofbangladeshmilitaryacademy.srobona.Quartermaster.Model;

import java.io.Serializable;
import java.time.LocalDate;

    public class StockTransaction implements Serializable {

        private static final long serialVersionUID = 1L;

        private String transactionId;
        private String recipientId;
        private String recipientName;
        private String itemId;
        private String itemName;

        public String getTransactionId() {
            return transactionId;
        }

        public String getRecipientId() {
            return recipientId;
        }

        public String getRecipientName() {
            return recipientName;
        }

        public String getItemId() {
            return itemId;
        }

        public String getItemName() {
            return itemName;
        }

        public int getQuantityIssued() {
            return quantityIssued;
        }

        public LocalDate getIssueDate() {
            return issueDate;
        }

        private int quantityIssued;
        private LocalDate issueDate;

        public StockTransaction(String transactionId, String recipientId,
                                String recipientName, String itemId,
                                String itemName, int quantityIssued,
                                LocalDate issueDate) {

            this.transactionId = transactionId;
            this.recipientId = recipientId;
            this.recipientName = recipientName;
            this.itemId = itemId;
            this.itemName = itemName;
            this.quantityIssued = quantityIssued;
            this.issueDate = issueDate;
        }


        }



