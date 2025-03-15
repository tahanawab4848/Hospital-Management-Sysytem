public class Doctor extends Person {
    private String specialty;
    private String qualification;
    private boolean available;

    public Doctor(String id, String name, int age, String gender, String contact,
            String specialty, String qualification) {
        super(id, name, age, gender, contact);
        this.specialty = specialty;
        this.qualification = qualification;
        this.available = true;
    }

    public String getSpecialty() {
        return specialty;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailability(boolean available) {
        this.available = available;
    }

    @Override
    public void displayInfo() {
        System.out.println("Dr. " + getName() + " | " + specialty +
                " | Available: " + (available ? "Yes" : "No"));
    }
}