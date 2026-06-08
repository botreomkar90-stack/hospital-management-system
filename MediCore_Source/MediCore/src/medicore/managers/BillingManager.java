package medicore.managers;

import medicore.models.Bill;
import medicore.models.Patient;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class BillingManager {
    private Map<String, Bill> bills = new HashMap<>();
    private int idCounter = 1;
    private static final String FILE = "data/bills.dat";
    private static final double CONSULTATION_FEE = 500.0;

    public BillingManager() { loadData(); }

    public String generateId() { return String.format("BILL%04d", idCounter++); }

    public String today() {
        return LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
    }

    public void generateBill(Scanner sc, PatientManager pm, WardManager wm, PharmacyManager phm) {
        System.out.println("\n--- Generate Bill ---");
        System.out.print("Patient ID: "); String pid = sc.nextLine().trim();
        Patient p = pm.getPatient(pid);
        if (p == null) { System.out.println("❌ Patient not found."); return; }

        String billId = generateId();
        Bill bill = new Bill(billId, pid, p.getName(), today());

        // Consultation
        bill.addCharge("Consultation Fee", CONSULTATION_FEE);

        // Ward charges
        if (wm.isAdmitted(pid)) {
            System.out.print("Days admitted: "); int days = Integer.parseInt(sc.nextLine().trim());
            double wardCharge = wm.getWardCharges(pid, days);
            if (wardCharge > 0) bill.addCharge("Ward Charges (" + days + " days)", wardCharge);
        }

        // Medicine charges
        System.out.print("Add medicine charges? (y/n): ");
        if (sc.nextLine().trim().equalsIgnoreCase("y")) {
            double medCost = phm.prescribeMedicine(sc, pid);
            if (medCost > 0) bill.addCharge("Medicine Charges", medCost);
        }

        // Extra charges
        System.out.print("Any extra charges? (y/n): ");
        if (sc.nextLine().trim().equalsIgnoreCase("y")) {
            System.out.print("Description: "); String desc = sc.nextLine().trim();
            System.out.print("Amount: "); double amt = Double.parseDouble(sc.nextLine().trim());
            bill.addCharge(desc, amt);
        }

        bills.put(billId, bill);
        saveData();
        System.out.println(bill);
    }

    public void viewBill(Scanner sc) {
        System.out.print("Bill ID: "); String id = sc.nextLine().trim();
        Bill b = bills.get(id);
        if (b != null) System.out.println(b);
        else System.out.println("❌ Bill not found.");
    }

    public void viewPatientBills(Scanner sc) {
        System.out.print("Patient ID: "); String pid = sc.nextLine().trim();
        bills.values().stream().filter(b -> b.getPatientId().equals(pid)).forEach(System.out::println);
    }

    public void makePayment(Scanner sc) {
        System.out.print("Bill ID: "); String id = sc.nextLine().trim();
        Bill b = bills.get(id);
        if (b == null) { System.out.println("❌ Bill not found."); return; }
        System.out.println(b);
        System.out.printf("Balance: ₹%.2f%n", b.getBalanceAmount());
        System.out.print("Amount to pay: ₹"); double amt = Double.parseDouble(sc.nextLine().trim());
        b.makePayment(amt);
        saveData();
        System.out.printf("✅ Payment recorded. Status: %s | Balance: ₹%.2f%n",
                b.getStatus(), b.getBalanceAmount());
    }

    public void viewUnpaidBills() {
        System.out.println("\n=== Unpaid / Partial Bills ===");
        bills.values().stream()
                .filter(b -> b.getStatus() != Bill.PaymentStatus.PAID)
                .forEach(b -> System.out.printf("Bill: %s | Patient: %s | Balance: ₹%.2f | Status: %s%n",
                        b.getBillId(), b.getPatientName(), b.getBalanceAmount(), b.getStatus()));
    }

    public void exportBill(Scanner sc) {
        System.out.print("Bill ID to export: "); String id = sc.nextLine().trim();
        Bill b = bills.get(id);
        if (b == null) { System.out.println("❌ Bill not found."); return; }
        FileManager.exportToText("exports/bill_" + id + ".txt", b.toString());
    }

    @SuppressWarnings("unchecked")
    private void loadData() {
        Object data = FileManager.load(FILE);
        if (data instanceof Map) {
            bills = (Map<String, Bill>) data;
            idCounter = bills.size() + 1;
        }
    }

    private void saveData() { FileManager.save(FILE, bills); }
}
