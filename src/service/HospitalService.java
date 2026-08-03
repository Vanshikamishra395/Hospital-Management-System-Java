package service;

import model.Appointment;
import model.Doctor;
import model.Patient;
import util.FileManager;

import java.util.ArrayList;

public class HospitalService {

    private ArrayList<Patient> patients;
    private ArrayList<Doctor> doctors;
    private ArrayList<Appointment> appointments;

    private int patientCounter;
    private int doctorCounter;
    private int appointmentCounter;

    public HospitalService() {

        patients = FileManager.loadData("data/patients.dat");
        doctors = FileManager.loadData("data/doctors.dat");
        appointments = FileManager.loadData("data/appointments.dat");

        patientCounter = patients.stream()
                .mapToInt(Patient::getId)
                .max()
                .orElse(1000);

        doctorCounter = doctors.stream()
                .mapToInt(Doctor::getId)
                .max()
                .orElse(500);

        appointmentCounter = appointments.stream()
                .mapToInt(Appointment::getAppointmentId)
                .max()
                .orElse(10000);
    }

    // ================= AUTO ID =================

    public int generatePatientId() {
        return ++patientCounter;
    }

    public int generateDoctorId() {
        return ++doctorCounter;
    }

    public int generateAppointmentId() {
        return ++appointmentCounter;
    }

    // ================= SAVE =================

    private void saveAllData() {

        FileManager.saveData(patients, "data/patients.dat");
        FileManager.saveData(doctors, "data/doctors.dat");
        FileManager.saveData(appointments, "data/appointments.dat");

    }

    // ================= PATIENT =================

    public void addPatient(Patient patient) {

        if (searchPatient(patient.getId()) != null) {
            System.out.println("Patient ID already exists.");
            return;
        }

        patients.add(patient);
        saveAllData();

        System.out.println("Patient added successfully.");
    }

    public void viewPatients() {

        if (patients.isEmpty()) {
            System.out.println("No patients found.");
            return;
        }

        for (Patient patient : patients) {
            System.out.println(patient);
        }
    }

    public Patient searchPatient(int id) {

        for (Patient patient : patients) {

            if (patient.getId() == id) {
                return patient;
            }
        }

        return null;
    }

    public boolean updatePatient(int id, String disease) {

        Patient patient = searchPatient(id);

        if (patient == null)
            return false;

        patient.setDisease(disease);

        saveAllData();

        return true;
    }

    public boolean deletePatient(int id) {

        Patient patient = searchPatient(id);

        if (patient != null) {

            patients.remove(patient);

            saveAllData();

            return true;
        }

        return false;
    }

    // ================= DOCTOR =================

    public void addDoctor(Doctor doctor) {

        if (searchDoctor(doctor.getId()) != null) {

            System.out.println("Doctor ID already exists.");
            return;
        }

        doctors.add(doctor);

        saveAllData();

        System.out.println("Doctor added successfully.");
    }

    public void viewDoctors() {

        if (doctors.isEmpty()) {

            System.out.println("No doctors found.");
            return;
        }

        for (Doctor doctor : doctors) {

            System.out.println(doctor);
        }
    }

    public Doctor searchDoctor(int id) {

        for (Doctor doctor : doctors) {

            if (doctor.getId() == id)
                return doctor;
        }

        return null;
    }

    public boolean deleteDoctor(int id) {

        Doctor doctor = searchDoctor(id);

        if (doctor != null) {

            doctors.remove(doctor);

            saveAllData();

            return true;
        }

        return false;
    }

    // ================= APPOINTMENT =================

    public void bookAppointment(Appointment appointment) {

        appointments.add(appointment);

        saveAllData();

        System.out.println("Appointment booked successfully.");
    }

    public void viewAppointments() {

        if (appointments.isEmpty()) {

            System.out.println("No appointments found.");
            return;
        }

        for (Appointment appointment : appointments) {

            System.out.println(appointment);
        }
    }

   public boolean deleteAppointment(int id) {

    for (int i = 0; i < appointments.size(); i++) {

        if (appointments.get(i).getAppointmentId() == id) {

            appointments.remove(i);

            saveAllData();

            return true;
        }
    }

    return false;
}
}