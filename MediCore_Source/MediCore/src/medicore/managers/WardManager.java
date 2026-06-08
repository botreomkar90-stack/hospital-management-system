package medicore.managers;

import medicore.models.Ward;
import java.util.*;

public class WardManager {
    private Map<String, Ward> wards = new HashMap<>();
    private Map<String, String[]> admissions = new HashMap<>(); // patientId -> [wardId, admitDate, days]
    private static final String FILE_WARDS = "data/wards.dat";
    private static final String FILE_ADMISSIONS = "data/admissions.dat";

    public WardManager() {
        loadData();
        if (wards.isEmpty()) seedWards();
    }

    private void seedWards() {
        wards.put("W001", new Ward("W001", "General Ward A", Ward.WardType.GENERAL, 20, 500));
        wards.put("W002", new Ward("W002", "ICU", Ward.WardType.ICU, 5, 3000));
        wards.put("W003", new Ward("W003", "Private Wing", Ward.WardType.PRIVATE, 10, 2000));
        saveData();
    }

    public void viewAllWards() {
        System.out.println("\n=== Ward Status ===");
        wards.values().forEach(w -> System.out.println(w + "\n"));
    }

    public void admitPatient(Scanner sc, PatientManager pm) {
        System.out.print("Patient ID : "); String pid = sc.nextLine().trim();
        if (!pm.exists(pid)) { System.out.println("❌ Patient not found."); return; }
        if (admissions.containsKey(pid)) { System.out.println("❌ Patient already admitted."); return; }

        System.out.println("Available Wards:");
        wards.values().stream().filter(Ward::hasAvailableBed).forEach(w ->
                System.out.printf("  %s - %s [%s] - ₹%.0f/day%n", w.getWardId(), w.getWardName(), w.getType(), w.getDailyCharge()));

        System.out.print("Ward ID    : "); String wid = sc.nextLine().trim();
        Ward ward = wards.get(wid);
        if (ward == null) { System.out.println("❌ Ward not found."); return; }
        if (!ward.hasAvailableBed()) { System.out.println("❌ No beds available."); return; }

        System.out.print("Admit Date (DD-MM-YYYY): "); String date = sc.nextLine().trim();

        ward.admitPatient();
        admissions.put(pid, new String[]{wid, date, "0"});
        saveData();
        System.out.println("✅ Patient admitted to " + ward.getWardName());
    }

    public void dischargePatient(Scanner sc) {
        System.out.print("Patient ID : "); String pid = sc.nextLine().trim();
        String[] info = admissions.get(pid);
        if (info == null) { System.out.println("❌ Patient not admitted."); return; }

        System.out.print("Days stayed: "); int days = Integer.parseInt(sc.nextLine().trim());
        Ward ward = wards.get(info[0]);

        double bill = ward.getDailyCharge() * days;
        ward.dischargePatient();
        admissions.remove(pid);
        saveData();
        System.out.printf("✅ Patient discharged. Ward charges: ₹%.2f (%d days x ₹%.2f)%n",
                bill, days, ward.getDailyCharge());
    }

    public double getWardCharges(String patientId, int days) {
        String[] info = admissions.get(patientId);
        if (info == null) return 0;
        Ward ward = wards.get(info[0]);
        return ward != null ? ward.getDailyCharge() * days : 0;
    }

    public boolean isAdmitted(String patientId) { return admissions.containsKey(patientId); }

    public void addWard(Scanner sc) {
        System.out.print("Ward ID   : "); String id = sc.nextLine().trim();
        System.out.print("Ward Name : "); String name = sc.nextLine().trim();
        System.out.println("Type: 1.GENERAL  2.ICU  3.PRIVATE");
        System.out.print("Choose: ");
        int t = Integer.parseInt(sc.nextLine().trim());
        Ward.WardType type = switch (t) { case 2 -> Ward.WardType.ICU; case 3 -> Ward.WardType.PRIVATE; default -> Ward.WardType.GENERAL; };
        System.out.print("Total Beds  : "); int beds = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Daily Charge: "); double charge = Double.parseDouble(sc.nextLine().trim());
        wards.put(id, new Ward(id, name, type, beds, charge));
        saveData();
        System.out.println("✅ Ward added.");
    }

    @SuppressWarnings("unchecked")
    private void loadData() {
        Object w = FileManager.load(FILE_WARDS);
        if (w instanceof Map) wards = (Map<String, Ward>) w;
        Object a = FileManager.load(FILE_ADMISSIONS);
        if (a instanceof Map) admissions = (Map<String, String[]>) a;
    }

    private void saveData() {
        FileManager.save(FILE_WARDS, wards);
        FileManager.save(FILE_ADMISSIONS, admissions);
    }
}
