import java.util.ArrayList;

public class Department {
    private String name;
    private ArrayList<Doctor> doctors = new ArrayList<>();

    public Department(String name) {
        this.name = name;
    }

    public void addDoctor(Doctor doctor) {
        doctors.add(doctor);
    }

    public ArrayList<Doctor> getDoctors() {
        return doctors;
    }

    public String getName() {
        return name;
    }

    public void showDoctors() {
        System.out.println("\nDoctors in " + name + " Department:");
        for (Doctor d : doctors) {
            d.displayInfo();
        }
    }
}