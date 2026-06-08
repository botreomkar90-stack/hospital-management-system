package medicore.models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Doctor implements Serializable {
    private static final long serialVersionUID = 1L;

    private String doctorId;
    private String name;
    private String specialization;
    private String department;
    private String contact;
    private List<String> availableSlots; // e.g. "MON-10:00", "TUE-14:00"

    public Doctor(String doctorId, String name, String specialization, String department, String contact) {
        this.doctorId = doctorId;
        this.name = name;
        this.specialization = specialization;
        this.department = department;
        this.contact = contact;
        this.availableSlots = new ArrayList<>();
    }

    // Getters
    public String getDoctorId() { return doctorId; }
    public String getName() { return name; }
    public String getSpecialization() { return specialization; }
    public String getDepartment() { return department; }
    public String getContact() { return contact; }
    public List<String> getAvailableSlots() { return availableSlots; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
    public void setDepartment(String department) { this.department = department; }
    public void setContact(String contact) { this.contact = contact; }

    public void addSlot(String slot) { availableSlots.add(slot); }
    public void removeSlot(String slot) { availableSlots.remove(slot); }
    public boolean isSlotAvailable(String slot) { return availableSlots.contains(slot); }

    @Override
    public String toString() {
        return String.format("┌─ Doctor ID      : %s\n│  Name          : Dr. %s\n│  Specialization: %s\n│  Department    : %s\n└─ Contact       : %s",
                doctorId, name, specialization, department, contact);
    }
}
