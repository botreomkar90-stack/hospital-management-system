package medicore.models;

import java.io.Serializable;

public class Ward implements Serializable {
    private static final long serialVersionUID = 1L;

    public enum WardType { GENERAL, ICU, PRIVATE }
    public enum BedStatus { AVAILABLE, OCCUPIED }

    private String wardId;
    private String wardName;
    private WardType type;
    private int totalBeds;
    private int occupiedBeds;
    private double dailyCharge;

    public Ward(String wardId, String wardName, WardType type, int totalBeds, double dailyCharge) {
        this.wardId = wardId;
        this.wardName = wardName;
        this.type = type;
        this.totalBeds = totalBeds;
        this.occupiedBeds = 0;
        this.dailyCharge = dailyCharge;
    }

    // Getters
    public String getWardId() { return wardId; }
    public String getWardName() { return wardName; }
    public WardType getType() { return type; }
    public int getTotalBeds() { return totalBeds; }
    public int getOccupiedBeds() { return occupiedBeds; }
    public int getAvailableBeds() { return totalBeds - occupiedBeds; }
    public double getDailyCharge() { return dailyCharge; }

    public boolean admitPatient() {
        if (occupiedBeds < totalBeds) {
            occupiedBeds++;
            return true;
        }
        return false;
    }

    public boolean dischargePatient() {
        if (occupiedBeds > 0) {
            occupiedBeds--;
            return true;
        }
        return false;
    }

    public boolean hasAvailableBed() { return occupiedBeds < totalBeds; }

    @Override
    public String toString() {
        return String.format("┌─ Ward ID   : %s\n│  Name      : %s\n│  Type      : %s\n│  Beds      : %d/%d (Available: %d)\n└─ Charge/day: ₹%.2f",
                wardId, wardName, type, occupiedBeds, totalBeds, getAvailableBeds(), dailyCharge);
    }
}
