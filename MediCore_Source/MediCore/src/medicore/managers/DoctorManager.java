package medicore.managers;

import medicore.models.Doctor;
import java.util.*;

public class DoctorManager {
    private Map<String, Doctor> doctors = new HashMap<>();
    private int idCounter = 1;
    private static final String FILE = "data/doctors.dat";

    public DoctorManager() {
        loadData();
        if (doctors.isEmpty()) seedDoctors();
    }

    private void seedDoctors() {
        Doctor d1 = new Doctor("D001", "Sharma", "Cardiologist", "Cardiology", "9876500001");
        d1.addSlot("MON-10:00"); d1.addSlot("WED-14:00"); d1.addSlot("FRI-11:00");
        Doctor d2 = new Doctor("D002", "Patil", "Orthopedist", "Orthopedics", "9876500002");
        d2.addSlot("TUE-09:00"); d2.addSlot("THU-15:00");
        doctors.put("D001", d1);
        doctors.put("D002", d2);
        idCounter = 3;
        saveData();
    }

    public String generateId() { return String.format("D%03d", idCounter++); }

    public void addDoctor(Scanner sc) {
        System.out.println("\n--- Add New Doctor ---");
        System.out.print("Name           : "); String name = sc.nextLine().trim();
        System.out.print("Specialization : "); String spec = sc.nextLine().trim();
        System.out.print("Department     : "); String dept = sc.nextLine().trim();
        System.out.print("Contact        : "); String contact = sc.nextLine().trim();

        String id = generateId();
        Doctor d = new Doctor(id, name, spec, dept, contact);

        System.out.print("Add time slots? (y/n): ");
        if (sc.nextLine().trim().equalsIgnoreCase("y")) {
            System.out.println("Enter slots (e.g. MON-10:00), type 'done' to finish:");
            while (true) {
                String slot = sc.nextLine().trim();
                if (slot.equalsIgnoreCase("done")) break;
                d.addSlot(slot);
            }
        }

        doctors.put(id, d);
        saveData();
        System.out.println("✅ Doctor added! ID: " + id);
    }

    public void viewAllDoctors() {
        if (doctors.isEmpty()) { System.out.println("No doctors found."); return; }
        System.out.println("\n=== All Doctors ===");
        doctors.values().forEach(d -> System.out.println(d + "\n   Slots: " + d.getAvailableSlots() + "\n"));
    }

    public void viewByDepartment(Scanner sc) {
        System.out.print("Enter department: ");
        String dept = sc.nextLine().trim().toLowerCase();
        doctors.values().stream()
                .filter(d -> d.getDepartment().toLowerCase().contains(dept))
                .forEach(d -> System.out.println(d + "\n"));
    }

    public void updateDoctor(Scanner sc) {
        System.out.print("Enter Doctor ID: ");
        String id = sc.nextLine().trim();
        Doctor d = doctors.get(id);
        if (d == null) { System.out.println("❌ Doctor not found."); return; }

        System.out.println("1. Name  2. Specialization  3. Department  4. Contact  5. Add Slot  6. Remove Slot");
        System.out.print("Choose: ");
        int ch = Integer.parseInt(sc.nextLine().trim());
        switch (ch) {
            case 1 -> { System.out.print("New Name: "); d.setName(sc.nextLine().trim()); }
            case 2 -> { System.out.print("New Specialization: "); d.setSpecialization(sc.nextLine().trim()); }
            case 3 -> { System.out.print("New Department: "); d.setDepartment(sc.nextLine().trim()); }
            case 4 -> { System.out.print("New Contact: "); d.setContact(sc.nextLine().trim()); }
            case 5 -> { System.out.print("Slot to add (e.g. MON-10:00): "); d.addSlot(sc.nextLine().trim()); }
            case 6 -> { System.out.print("Slot to remove: "); d.removeSlot(sc.nextLine().trim()); }
            default -> System.out.println("Invalid choice.");
        }
        saveData();
        System.out.println("✅ Doctor updated.");
    }

    public void removeDoctor(Scanner sc) {
        System.out.print("Enter Doctor ID: ");
        String id = sc.nextLine().trim();
        if (doctors.remove(id) != null) {
            saveData();
            System.out.println("✅ Doctor removed.");
        } else System.out.println("❌ Doctor not found.");
    }

    public Doctor getDoctor(String id) { return doctors.get(id); }
    public boolean exists(String id) { return doctors.containsKey(id); }

    @SuppressWarnings("unchecked")
    private void loadData() {
        Object data = FileManager.load(FILE);
        if (data instanceof Map) {
            doctors = (Map<String, Doctor>) data;
            idCounter = doctors.size() + 1;
        }
    }

    private void saveData() { FileManager.save(FILE, doctors); }
}
