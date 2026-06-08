package medicore.models;

import java.io.Serializable;

public class Appointment implements Serializable {
    private static final long serialVersionUID = 1L;

    public enum Status { SCHEDULED, COMPLETED, CANCELLED, RESCHEDULED }

    private String appointmentId;
    private String patientId;
    private String doctorId;
    private String date;       // "DD-MM-YYYY"
    private String timeSlot;   // "10:00"
    private String reason;
    private Status status;

    public Appointment(String appointmentId, String patientId, String doctorId, String date, String timeSlot, String reason) {
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.date = date;
        this.timeSlot = timeSlot;
        this.reason = reason;
        this.status = Status.SCHEDULED;
    }

    // Getters
    public String getAppointmentId() { return appointmentId; }
    public String getPatientId() { return patientId; }
    public String getDoctorId() { return doctorId; }
    public String getDate() { return date; }
    public String getTimeSlot() { return timeSlot; }
    public String getReason() { return reason; }
    public Status getStatus() { return status; }

    // Setters
    public void setStatus(Status status) { this.status = status; }
    public void setDate(String date) { this.date = date; }
    public void setTimeSlot(String timeSlot) { this.timeSlot = timeSlot; }

    @Override
    public String toString() {
        return String.format("┌─ Appt ID  : %s\n│  Patient  : %s  |  Doctor: %s\n│  Date     : %s  |  Time: %s\n│  Reason   : %s\n└─ Status   : %s",
                appointmentId, patientId, doctorId, date, timeSlot, reason, status);
    }
}
