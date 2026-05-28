# Hospital Management System

A Java-based console application for managing hospital operations including patients, doctors, departments, and appointments.

## Features

- **Patient Management**: Add and manage patient records with personal and medical information
- **Department Management**: Organize doctors into different departments (e.g., Cardiology, Neurology)
- **Doctor Management**: Maintain doctor profiles with qualifications and specializations
- **Appointment Scheduling**: Book appointments between patients and doctors
- **View Records**: Display all patients and appointments in the system

## Project Structure

```
├── Person.java           # Base class for hospital staff and patients
├── Patient.java          # Patient information and details
├── Doctor.java           # Doctor information and specialization
├── Department.java       # Department with doctors
├── Appointment.java      # Appointment details and management
├── Hospital.java         # Main hospital management class
└── Main.java             # Console menu interface
```

## Class Overview

### Person (Base Class)

Base class containing common attributes for people in the hospital system:

- ID, Name, Age, Gender, Contact

### Patient

Extends Person with additional medical information:

- Blood Group
- Patient-specific ID

### Doctor

Extends Person with professional details:

- Specialization
- Qualifications
- Doctor ID

### Department

Manages a collection of doctors:

- Department Name
- List of doctors
- Methods to add doctors and display doctor information

### Appointment

Manages appointment records:

- Appointment ID
- Patient and Doctor reference
- Appointment date and time
- Display appointment details

### Hospital

Main management class:

- Hospital Name
- Collections for departments, patients, and appointments
- Methods to add and manage all entities
- Display methods for viewing all records

### Main

Provides an interactive console menu:

1. Add Patient
2. Book Appointment
3. View All Patients
4. View All Appointments
5. Exit

## Compilation

```bash
javac *.java
```

## Running the Application

```bash
java Main
```

## Usage Example

1. **Add a Patient**: Select option 1, enter patient details (ID, Name, Age, Gender, Contact, Blood Group)
2. **Book an Appointment**: Select option 2, enter patient ID, choose an available doctor
3. **View Patients**: Select option 3 to see all registered patients
4. **View Appointments**: Select option 4 to see all scheduled appointments

## Sample Data

The system comes pre-loaded with:

- **Hospital**: City Care Hospital
- **Departments**: Cardiology, Neurology
- **Doctors**:
  - Dr. Ahmed Khan (Cardiologist) - ID: D001
  - Dr. Sara Malik (Neurologist) - ID: D002

## Requirements

- Java JDK 8 or higher
- Text-based console environment

## Future Enhancements

- Database integration for persistent storage
- GUI implementation using Swing or JavaFX
- Doctor availability management
- Appointment rescheduling and cancellation
- Patient medical history tracking
- Billing and payment management

## License

This project is open source and available for educational purposes.
