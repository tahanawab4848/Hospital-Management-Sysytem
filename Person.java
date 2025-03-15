public abstract class Person {
    private String id;
    private String name;
    private int age;
    private String gender;
    private String contact;

    public Person(String id, String name, int age, String gender, String contact) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.contact = contact;
    }

    // Getters and Setters
    public String getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getGender() { return gender; }
    public String getContact() { return contact; }

    public void setContact(String contact) { this.contact = contact; }

    public abstract void displayInfo();
}