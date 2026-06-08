package medicore.models;

import java.io.Serializable;

public class Medicine implements Serializable {
    private static final long serialVersionUID = 1L;

    private String medicineId;
    private String name;
    private String category;
    private int quantity;
    private double pricePerUnit;
    private int lowStockThreshold;
    private String expiryDate;

    public Medicine(String medicineId, String name, String category, int quantity, double pricePerUnit, String expiryDate) {
        this.medicineId = medicineId;
        this.name = name;
        this.category = category;
        this.quantity = quantity;
        this.pricePerUnit = pricePerUnit;
        this.lowStockThreshold = 10;
        this.expiryDate = expiryDate;
    }

    // Getters
    public String getMedicineId() { return medicineId; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public int getQuantity() { return quantity; }
    public double getPricePerUnit() { return pricePerUnit; }
    public int getLowStockThreshold() { return lowStockThreshold; }
    public String getExpiryDate() { return expiryDate; }

    // Setters
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setPricePerUnit(double pricePerUnit) { this.pricePerUnit = pricePerUnit; }
    public void setLowStockThreshold(int threshold) { this.lowStockThreshold = threshold; }
    public void setExpiryDate(String expiryDate) { this.expiryDate = expiryDate; }

    public boolean isLowStock() { return quantity <= lowStockThreshold; }

    public boolean dispense(int units) {
        if (quantity >= units) {
            quantity -= units;
            return true;
        }
        return false;
    }

    public void restock(int units) { quantity += units; }

    @Override
    public String toString() {
        String alert = isLowStock() ? " ⚠️ LOW STOCK" : "";
        return String.format("┌─ Med ID    : %s\n│  Name      : %s  [%s]\n│  Stock     : %d units%s\n│  Price     : ₹%.2f/unit\n└─ Expiry    : %s",
                medicineId, name, category, quantity, alert, pricePerUnit, expiryDate);
    }
}
