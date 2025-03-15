import java.util.ArrayList;

public class Hospital {
    private String name;
    private ArrayList<Department> departments = new ArrayList<>();
    private ArrayList<Patient> patients = new ArrayList<>();
    private ArrayList<Appointment> appointments = new ArrayList<>();

    public Hospital(String name) {
        this.name = name;
    }

    public void addDepartment(Department dept) {
        departments.add(dept);
    }

    public void addPatient(Patient patient) {
        patients.add(patient);
    }

    public void addAppointment(Appointment appointment) {
        appointments.add(appointment);
    }

    public ArrayList<Patient> getPatients() {
        return patients;
    }

    public ArrayList<Appointment> getAppointments() {
        return appointments;
    }

    public void showAllPatients() {
        System.out.println("\n=== All Patients ===");
        for (Patient p : patients) {
            p.displayInfo();
        }
    }

    public void showAllAppointments() {
        System.out.println("\n=== All Appointments ===");
        for (Appointment a : appointments) {
            a.displayAppointment();
        }
    }
}