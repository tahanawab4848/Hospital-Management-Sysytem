import java.time.LocalDateTime;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Hospital hospital = new Hospital("City Care Hospital");
        Scanner sc = new Scanner(System.in);

        // Sample Data
        Department cardio = new Department("Cardiology");
        Department neuro = new Department("Neurology");

        Doctor d1 = new Doctor("D001", "Ahmed Khan", 45, "Male", "0300-1234567", "Cardiologist", "MBBS, FCPS");
        Doctor d2 = new Doctor("D002", "Sara Malik", 38, "Female", "0300-9876543", "Neurologist", "MBBS, FCPS");

        cardio.addDoctor(d1);
        neuro.addDoctor(d2);

        hospital.addDepartment(cardio);
        hospital.addDepartment(neuro);

        while (true) {
            System.out.println("\n=== HOSPITAL MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Patient");
            System.out.println("2. Book Appointment");
            System.out.println("3. View All Patients");
            System.out.println("4. View All Appointments");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Patient ID: ");
                    String pid = sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Gender: ");
                    String gender = sc.nextLine();
                    System.out.print("Contact: ");
                    String contact = sc.nextLine();
                    System.out.print("Blood Group: ");
                    String blood = sc.nextLine();

                    Patient p = new Patient(pid, name, age, gender, contact, blood);
                    hospital.addPatient(p);
                    System.out.println("Patient added successfully!");
                    break;

                case 2:
                    System.out.print("Patient ID: ");
                    String patId = sc.nextLine();
                    Patient patient = null;
                    for (Patient pt : hospital.getPatients()) {
                        if (pt.getId().equals(patId)) {
                            patient = pt;
                            break;
                        }
                    }
                    if (patient == null) {
                        System.out.println("Patient not found!");
                        break;
                    }

                    System.out.println("Available Doctors:");
                    cardio.showDoctors();
                    neuro.showDoctors();

                    System.out.print("Enter Doctor ID: ");
                    String docId = sc.nextLine();
                    Doctor doctor = null;
                    // Simple search (you can improve this)
                    if (docId.equals("D001"))
                        doctor = d1;
                    else if (docId.equals("D002"))
                        doctor = d2;

                    if (doctor != null) {
                        LocalDateTime now = LocalDateTime.now().plusDays(1);
                        Appointment app = new Appointment("APP" + (hospital.getAppointments().size() + 1), patient,
                                doctor, now);
                        hospital.addAppointment(app);
                        System.out.println("Appointment booked successfully!");
                    }
                    break;

                case 3:
                    hospital.showAllPatients();
                    break;

                case 4:
                    hospital.showAllAppointments();
                    break;

                case 5:
                    System.out.println("Thank you for using Hospital Management System!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}