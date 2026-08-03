import model.Appointment;
import model.Doctor;
import model.Patient;
import service.HospitalService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HospitalService hospital = new HospitalService();

        while (true) {

            System.out.println("\n========== HOSPITAL MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Update Patient Disease");
            System.out.println("5. Delete Patient");
            System.out.println("6. Add Doctor");
            System.out.println("7. View Doctors");
            System.out.println("8. Search Doctor");
            System.out.println("9. Delete Doctor");
            System.out.println("10. Book Appointment");
            System.out.println("11. View Appointments");
            System.out.println("12. Delete Appointment");
            System.out.println("0. Exit");
            System.out.print("\nEnter Choice : ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    int pid = hospital.generatePatientId();
                    System.out.println("Generated Patient ID : " + pid);

                    System.out.print("Enter Name : ");
                    String pname = sc.nextLine();

                    System.out.print("Enter Age : ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Gender : ");
                    String gender = sc.nextLine();

                    System.out.print("Enter Disease : ");
                    String disease = sc.nextLine();

                    hospital.addPatient(new Patient(pid, pname, age, gender, disease));
                    break;

                case 2:

                    hospital.viewPatients();
                    break;

                case 3:

                    System.out.print("Enter Patient ID : ");
                    int searchPatient = sc.nextInt();

                    Patient patient = hospital.searchPatient(searchPatient);

                    if (patient != null)
                        System.out.println(patient);
                    else
                        System.out.println("Patient not found.");

                    break;

                case 4:

                    System.out.print("Enter Patient ID : ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Disease : ");
                    String newDisease = sc.nextLine();

                    if (hospital.updatePatient(updateId, newDisease))
                        System.out.println("Patient Updated Successfully.");
                    else
                        System.out.println("Patient Not Found.");

                    break;

                case 5:

                    System.out.print("Enter Patient ID : ");
                    int deletePatient = sc.nextInt();

                    if (hospital.deletePatient(deletePatient))
                        System.out.println("Patient Deleted.");
                    else
                        System.out.println("Patient Not Found.");

                    break;

                case 6:

                    int did = hospital.generateDoctorId();
                    System.out.println("Generated Doctor ID : " + did);

                    System.out.print("Enter Doctor Name : ");
                    String dname = sc.nextLine();

                    System.out.print("Enter Specialization : ");
                    String specialization = sc.nextLine();

                    hospital.addDoctor(new Doctor(did, dname, specialization));

                    break;

                case 7:

                    hospital.viewDoctors();
                    break;

                case 8:

                    System.out.print("Enter Doctor ID : ");
                    int searchDoctor = sc.nextInt();

                    Doctor doctor = hospital.searchDoctor(searchDoctor);

                    if (doctor != null)
                        System.out.println(doctor);
                    else
                        System.out.println("Doctor Not Found.");

                    break;

                case 9:

                    System.out.print("Enter Doctor ID : ");
                    int deleteDoctor = sc.nextInt();

                    if (hospital.deleteDoctor(deleteDoctor))
                        System.out.println("Doctor Deleted.");
                    else
                        System.out.println("Doctor Not Found.");

                    break;

                case 10:

                    int aid = hospital.generateAppointmentId();
                    System.out.println("Generated Appointment ID : " + aid);

                    System.out.print("Enter Patient ID : ");
                    int patientId = sc.nextInt();

                    System.out.print("Enter Doctor ID : ");
                    int doctorId = sc.nextInt();
                    sc.nextLine();

                    if (hospital.searchPatient(patientId) == null) {
                        System.out.println("Patient does not exist.");
                        break;
                    }

                    if (hospital.searchDoctor(doctorId) == null) {
                        System.out.println("Doctor does not exist.");
                        break;
                    }

                    System.out.print("Enter Appointment Date (DD-MM-YYYY) : ");
                    String date = sc.nextLine();

                    hospital.bookAppointment(
                            new Appointment(aid, patientId, doctorId, date)
                    );

                    break;

                case 11:

                    hospital.viewAppointments();
                    break;

                case 12:

                    System.out.print("Enter Appointment ID : ");
                    int deleteAppointment = sc.nextInt();

                    if (hospital.deleteAppointment(deleteAppointment))
                        System.out.println("Appointment Deleted.");
                    else
                        System.out.println("Appointment Not Found.");

                    break;

                case 0:

                    System.out.println("\nThank you for using Hospital Management System!");
                    sc.close();
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice.");
            }
        }
    }
}