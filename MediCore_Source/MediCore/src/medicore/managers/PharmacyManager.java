package medicore.managers;

import medicore.models.Medicine;
import java.util.*;

public class PharmacyManager {
    private Map<String, Medicine> inventory = new HashMap<>();
    private int idCounter = 1;
    private static final String FILE = "data/medicines.dat";

    public PharmacyManager() {
        loadData();
        if (inventory.isEmpty()) seedMedicines();
    }

    private void seedMedicines() {
        inventory.put("M001", new Medicine("M001", "Paracetamol", "Analgesic", 100, 2.5, "12-2026"));
        inventory.put("M002", new Medicine("M002", "Amoxicillin", "Antibiotic", 50, 15.0, "06-2026"));
        inventory.put("M003", new Medicine("M003", "Omeprazole", "Antacid", 8, 12.0, "09-2026"));
        idCounter = 4;
        saveData();
    }

    public String generateId() { return String.format("M%03d", idCounter++); }

    public void addMedicine(Scanner sc) {
        System.out.println("\n--- Add Medicine ---");
        System.out.print("Name          : "); String name = sc.nextLine().trim();
        System.out.print("Category      : "); String cat = sc.nextLine().trim();
        System.out.print("Quantity      : "); int qty = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Price/unit (₹): "); double price = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Expiry (MM-YYYY): "); String expiry = sc.nextLine().trim();

        String id = generateId();
        inventory.put(id, new Medicine(id, name, cat, qty, price, expiry));
        saveData();
        System.out.println("✅ Medicine added! ID: " + id);
    }

    public void viewInventory() {
        System.out.println("\n=== Pharmacy Inventory ===");
        if (inventory.isEmpty()) { System.out.println("No medicines."); return; }
        inventory.values().forEach(m -> System.out.println(m + "\n"));
    }

    public void checkLowStock() {
        System.out.println("\n⚠️ Low Stock Alerts:");
        boolean any = false;
        for (Medicine m : inventory.values()) {
            if (m.isLowStock()) { System.out.println("  - " + m.getName() + " | Stock: " + m.getQuantity()); any = true; }
        }
        if (!any) System.out.println("All medicines sufficiently stocked ✅");
    }

    public void restockMedicine(Scanner sc) {
        System.out.print("Medicine ID: "); String id = sc.nextLine().trim();
        Medicine m = inventory.get(id);
        if (m == null) { System.out.println("❌ Medicine not found."); return; }
        System.out.print("Units to add: "); int units = Integer.parseInt(sc.nextLine().trim());
        m.restock(units);
        saveData();
        System.out.println("✅ Restocked. New quantity: " + m.getQuantity());
    }

    public double prescribeMedicine(Scanner sc, String patientId) {
        System.out.println("\n--- Prescribe Medicine ---");
        double totalCost = 0;
        while (true) {
            System.out.print("Medicine ID (or 'done'): "); String id = sc.nextLine().trim();
            if (id.equalsIgnoreCase("done")) break;
            Medicine m = inventory.get(id);
            if (m == null) { System.out.println("❌ Not found."); continue; }
            System.out.print("Quantity: "); int qty = Integer.parseInt(sc.nextLine().trim());
            if (m.dispense(qty)) {
                double cost = qty * m.getPricePerUnit();
                totalCost += cost;
                System.out.printf("✅ Dispensed %d x %s = ₹%.2f%n", qty, m.getName(), cost);
                if (m.isLowStock()) System.out.println("⚠️ Low stock alert for " + m.getName());
            } else {
                System.out.println("❌ Insufficient stock. Available: " + m.getQuantity());
            }
        }
        saveData();
        return totalCost;
    }

    public void updateMedicine(Scanner sc) {
        System.out.print("Medicine ID: "); String id = sc.nextLine().trim();
        Medicine m = inventory.get(id);
        if (m == null) { System.out.println("❌ Not found."); return; }
        System.out.println("1.Price  2.Expiry  3.Low Stock Threshold");
        System.out.print("Choose: "); int ch = Integer.parseInt(sc.nextLine().trim());
        switch (ch) {
            case 1 -> { System.out.print("New price: "); m.setPricePerUnit(Double.parseDouble(sc.nextLine().trim())); }
            case 2 -> { System.out.print("New expiry: "); m.setExpiryDate(sc.nextLine().trim()); }
            case 3 -> { System.out.print("Threshold: "); m.setLowStockThreshold(Integer.parseInt(sc.nextLine().trim())); }
        }
        saveData();
        System.out.println("✅ Updated.");
    }

    @SuppressWarnings("unchecked")
    private void loadData() {
        Object data = FileManager.load(FILE);
        if (data instanceof Map) {
            inventory = (Map<String, Medicine>) data;
            idCounter = inventory.size() + 1;
        }
    }

    private void saveData() { FileManager.save(FILE, inventory); }
}
