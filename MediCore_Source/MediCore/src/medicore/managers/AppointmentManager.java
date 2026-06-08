package medicore.managers;

import medicore.models.Appointment;
import medicore.models.Doctor;
import medicore.models.Patient;
import java.util.*;

public class AppointmentManager {
    private Map<String, Appointment> appointments = new HashMap<>();
    private int idCounter = 1;
    private static final String FILE = "data/appointments.dat";

    public AppointmentManager() { loadData(); }

    public String generateId() { return String.format("APT%04d", idCounter++); }

    public void bookAppointment(Scanner sc, PatientManager pm, DoctorManager dm) {
        System.out.println("\n--- Book Appointment ---");
        System.out.print("Patient ID : "); String pid = sc.nextLine().trim();
        if (!pm.exists(pid)) { System.out.println("❌ Patient not found."); return; }

        System.out.print("Doctor ID  : "); String did = sc.nextLine().trim();
        Doctor doc = dm.getDoctor(did);
        if (doc == null) { System.out.println("❌ Doctor not found."); return; }

        System.out.println("Available slots: " + doc.getAvailableSlots());
        System.out.print("Date (DD-MM-YYYY): "); String date = sc.nextLine().trim();
        System.out.print("Time Slot       : "); String slot = sc.nextLine().trim();

        // Double booking check
        boolean slotTaken = appointments.values().stream().anyMatch(a ->
                a.getDoctorId().equals(did) &&
                a.getDate().equals(date) &&
                a.getTimeSlot().equals(slot) &&
                a.getStatus() == Appointment.Status.SCHEDULED);

        if (slotTaken) { System.out.println("❌ This slot is already booked for Dr. " + doc.getName()); return; }

        System.out.print("Reason: "); String reason = sc.nextLine().trim();

        String id = generateId();
        appointments.put(id, new Appointment(id, pid, did, date, slot, reason));
        saveData();
        System.out.println("✅ Appointment booked! ID: " + id);
    }

    public void viewAllAppointments(DoctorManager dm, PatientManager pm) {
        if (appointments.isEmpty()) { System.out.println("No appointments found."); return; }
        System.out.println("\n=== All Appointments ===");
        for (Appointment a : appointments.values()) {
            Patient p = pm.getPatient(a.getPatientId());
            Doctor d = dm.getDoctor(a.getDoctorId());
            System.out.println(a);
            System.out.printf("   Patient: %s | Doctor: Dr. %s%n%n",
                    p != null ? p.getName() : "N/A",
                    d != null ? d.getName() : "N/A");
        }
    }

    public void viewByPatient(Scanner sc, PatientManager pm) {
        System.out.print("Enter Patient ID: ");
        String pid = sc.nextLine().trim();
        appointments.values().stream()
                .filter(a -> a.getPatientId().equals(pid))
                .forEach(System.out::println);
    }

    public void cancelAppointment(Scanner sc) {
        System.out.print("Enter Appointment ID to cancel: ");
        String id = sc.nextLine().trim();
        Appointment a = appointments.get(id);
        if (a == null) { System.out.println("❌ Appointment not found."); return; }
        a.setStatus(Appointment.Status.CANCELLED);
        saveData();
        System.out.println("✅ Appointment cancelled.");
    }

    public void rescheduleAppointment(Scanner sc, DoctorManager dm) {
        System.out.print("Enter Appointment ID to reschedule: ");
        String id = sc.nextLine().trim();
        Appointment a = appointments.get(id);
        if (a == null) { System.out.println("❌ Appointment not found."); return; }

        System.out.print("New Date (DD-MM-YYYY): "); String date = sc.nextLine().trim();
        System.out.print("New Time Slot        : "); String slot = sc.nextLine().trim();

        boolean taken = appointments.values().stream().anyMatch(ap ->
                ap.getDoctorId().equals(a.getDoctorId()) &&
                ap.getDate().equals(date) &&
                ap.getTimeSlot().equals(slot) &&
                ap.getStatus() == Appointment.Status.SCHEDULED &&
                !ap.getAppointmentId().equals(id));

        if (taken) { System.out.println("❌ Slot already booked."); return; }

        a.setDate(date);
        a.setTimeSlot(slot);
        a.setStatus(Appointment.Status.RESCHEDULED);
        saveData();
        System.out.println("✅ Appointment rescheduled.");
    }

    public void markCompleted(Scanner sc) {
        System.out.print("Enter Appointment ID: ");
        String id = sc.nextLine().trim();
        Appointment a = appointments.get(id);
        if (a != null) { a.setStatus(Appointment.Status.COMPLETED); saveData(); System.out.println("✅ Marked as completed."); }
        else System.out.println("❌ Not found.");
    }

    @SuppressWarnings("unchecked")
    private void loadData() {
        Object data = FileManager.load(FILE);
        if (data instanceof Map) {
            appointments = (Map<String, Appointment>) data;
            idCounter = appointments.size() + 1;
        }
    }

    private void saveData() { FileManager.save(FILE, appointments); }
}
