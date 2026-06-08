package medicore.models;

import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;

public class Bill implements Serializable {
    private static final long serialVersionUID = 1L;

    public enum PaymentStatus { PAID, UNPAID, PARTIAL }

    private String billId;
    private String patientId;
    private String patientName;
    private Map<String, Double> charges; // description -> amount
    private double totalAmount;
    private double paidAmount;
    private PaymentStatus status;
    private String generatedDate;

    public Bill(String billId, String patientId, String patientName, String generatedDate) {
        this.billId = billId;
        this.patientId = patientId;
        this.patientName = patientName;
        this.generatedDate = generatedDate;
        this.charges = new LinkedHashMap<>();
        this.paidAmount = 0;
        this.status = PaymentStatus.UNPAID;
    }

    public void addCharge(String description, double amount) {
        charges.put(description, amount);
        totalAmount += amount;
    }

    public void makePayment(double amount) {
        paidAmount += amount;
        if (paidAmount >= totalAmount) status = PaymentStatus.PAID;
        else if (paidAmount > 0) status = PaymentStatus.PARTIAL;
    }

    // Getters
    public String getBillId() { return billId; }
    public String getPatientId() { return patientId; }
    public String getPatientName() { return patientName; }
    public Map<String, Double> getCharges() { return charges; }
    public double getTotalAmount() { return totalAmount; }
    public double getPaidAmount() { return paidAmount; }
    public double getBalanceAmount() { return totalAmount - paidAmount; }
    public PaymentStatus getStatus() { return status; }
    public String getGeneratedDate() { return generatedDate; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n╔══════════════════════════════════════╗\n");
        sb.append("║          MEDICORE HMS - BILL          ║\n");
        sb.append("╠══════════════════════════════════════╣\n");
        sb.append(String.format("║ Bill ID   : %-24s║\n", billId));
        sb.append(String.format("║ Patient   : %-24s║\n", patientName));
        sb.append(String.format("║ Date      : %-24s║\n", generatedDate));
        sb.append("╠══════════════════════════════════════╣\n");
        sb.append("║ CHARGES                               ║\n");
        charges.forEach((desc, amt) ->
                sb.append(String.format("║  %-22s: ₹%-9.2f║\n", desc, amt)));
        sb.append("╠══════════════════════════════════════╣\n");
        sb.append(String.format("║ Total     : ₹%-24.2f║\n", totalAmount));
        sb.append(String.format("║ Paid      : ₹%-24.2f║\n", paidAmount));
        sb.append(String.format("║ Balance   : ₹%-24.2f║\n", getBalanceAmount()));
        sb.append(String.format("║ Status    : %-24s║\n", status));
        sb.append("╚══════════════════════════════════════╝");
        return sb.toString();
    }
}
