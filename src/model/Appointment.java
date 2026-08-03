package model;

import java.io.Serializable;

public class Appointment implements Serializable {

    private static final long serialVersionUID = 1L;

    private int appointmentId;
    private int patientId;
    private int doctorId;
    private String date;

    public Appointment(int appointmentId, int patientId, int doctorId, String date) {
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.date = date;
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public int getPatientId() {
        return patientId;
    }

    public int getDoctorId() {
        return doctorId;
    }

    public String getDate() {
        return date;
    }

    @Override
    public String toString() {
        return "Appointment ID : " + appointmentId +
                "\nPatient ID     : " + patientId +
                "\nDoctor ID      : " + doctorId +
                "\nDate           : " + date +
                "\n-------------------------";
    }
}