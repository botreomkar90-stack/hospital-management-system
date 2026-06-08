package medicore.managers;

import medicore.models.Patient;
import java.util.*;

public class PatientManager {
    private Map<String, Patient> patients = new HashMap<>();
    private int idCounter = 1;
    private static final String FILE = "data/patients.dat";

    public PatientManager() { loadData(); }

    public String generateId() {
        return String.format("P%04d", idCounter++);
    }

    public void registerPatient(Scanner sc) {
        System.out.println("\n--- Register New Patient ---");
        System.out.print("Name        : "); String name = sc.nextLine().trim();
        System.out.print("Age         : "); int age = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Blood Group : "); String blood = sc.nextLine().trim();
        System.out.print("Contact     : "); String contact = sc.nextLine().trim();
        System.out.print("Address     : "); String address = sc.nextLine().trim();

        String id = generateId();
        Patient p = new Patient(id, name, age, blood, contact);
        p.setAddress(address);
        patients.put(id, p);
        saveData();
        System.out.println("✅ Patient registered! ID: " + id);
    }

    public void viewAllPatients() {
        if (patients.isEmpty()) { System.out.println("No patients found."); return; }
        System.out.println("\n=== All Patients ===");
        patients.values().forEach(p -> System.out.println(p + "\n"));
    }

    public void searchPatient(Scanner sc) {
        System.out.print("Enter Patient ID or Name: ");
        String query = sc.nextLine().trim().toLowerCase();
        boolean found = false;
        for (Patient p : patients.values()) {
            if (p.getPatientId().toLowerCase().contains(query) || p.getName().toLowerCase().contains(query)) {
                System.out.println(p);
                found = true;
            }
        }
        if (!found) System.out.println("❌ No patient found for: " + query);
    }

    public void updatePatient(Scanner sc) {
        System.out.print("Enter Patient ID to update: ");
        String id = sc.nextLine().trim();
        Patient p = patients.get(id);
        if (p == null) { System.out.println("❌ Patient not found."); return; }

        System.out.println("1. Name  2. Age  3. Contact  4. Medical History");
        System.out.print("Choose field: ");
        int choice = Integer.parseInt(sc.nextLine().trim());
        switch (choice) {
            case 1 -> { System.out.print("New Name: "); p.setName(sc.nextLine().trim()); }
            case 2 -> { System.out.print("New Age: "); p.setAge(Integer.parseInt(sc.nextLine().trim())); }
            case 3 -> { System.out.print("New Contact: "); p.setContact(sc.nextLine().trim()); }
            case 4 -> { System.out.print("Medical History: "); p.setMedicalHistory(sc.nextLine().trim()); }
            default -> System.out.println("Invalid choice.");
        }
        saveData();
        System.out.println("✅ Patient updated.");
    }

    public void deletePatient(Scanner sc) {
        System.out.print("Enter Patient ID to delete: ");
        String id = sc.nextLine().trim();
        if (patients.remove(id) != null) {
            saveData();
            System.out.println("✅ Patient removed.");
        } else {
            System.out.println("❌ Patient not found.");
        }
    }

    public Patient getPatient(String id) { return patients.get(id); }
    public boolean exists(String id) { return patients.containsKey(id); }

    @SuppressWarnings("unchecked")
    private void loadData() {
        Object data = FileManager.load(FILE);
        if (data instanceof Map) {
            patients = (Map<String, Patient>) data;
            idCounter = patients.size() + 1;
        }
    }

    private void saveData() { FileManager.save(FILE, patients); }
}
