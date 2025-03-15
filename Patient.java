import java.util.ArrayList;

public class Patient extends Person {
    private String bloodGroup;
    private ArrayList<String> medicalHistory = new ArrayList<>();

    public Patient(String id, String name, int age, String gender, String contact, String bloodGroup) {
        super(id, name, age, gender, contact);
        this.bloodGroup = bloodGroup;
    }

    public void addMedicalHistory(String record) {
        medicalHistory.add(record);
    }

    public ArrayList<String> getMedicalHistory() {
        return medicalHistory;
    }

    @Override
    public void displayInfo() {
        System.out.println("Patient ID: " + getId() + " | Name: " + getName() +
                " | Age: " + getAge() + " | Blood Group: " + bloodGroup);
    }
}