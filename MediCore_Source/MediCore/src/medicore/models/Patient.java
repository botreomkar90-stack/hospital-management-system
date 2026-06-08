package medicore.models;

import java.io.Serializable;

public class Patient implements Serializable {
    private static final long serialVersionUID = 1L;

    private String patientId;
    private String name;
    private int age;
    private String bloodGroup;
    private String contact;
    private String address;
    private String medicalHistory;

    public Patient(String patientId, String name, int age, String bloodGroup, String contact) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.bloodGroup = bloodGroup;
        this.contact = contact;
    }

    // Getters
    public String getPatientId() { return patientId; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getBloodGroup() { return bloodGroup; }
    public String getContact() { return contact; }
    public String getAddress() { return address; }
    public String getMedicalHistory() { return medicalHistory; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setContact(String contact) { this.contact = contact; }
    public void setAddress(String address) { this.address = address; }
    public void setMedicalHistory(String medicalHistory) { this.medicalHistory = medicalHistory; }

    @Override
    public String toString() {
        return String.format("┌─ Patient ID : %s\n│  Name       : %s\n│  Age        : %d\n│  Blood Group: %s\n└─ Contact    : %s",
                patientId, name, age, bloodGroup, contact);
    }
}
