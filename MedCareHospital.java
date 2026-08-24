/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package medcare.hospital;


/**
 *
 * @author Student
 */

import java.util.ArrayList;
import java.util.Scanner;

public class MedCareHospital {

    static Scanner input = new Scanner(System.in);
    static ArrayList<Patient> patients = new ArrayList<>();
    static Bed[] beds = new Bed[20];

    enum Category {
        INPATIENT, OUTPATIENT, EMERGENCY
    }

    static class Patient {
        String id, firstName, surname, gender, condition;
        int age;
        Category category;

        Patient(String id, String firstName, String surname, int age,
                String gender, String condition, Category category) {
            this.id = id;
            this.firstName = firstName;
            this.surname = surname;
            this.age = age;
            this.gender = gender;
            this.condition = condition;
            this.category = category;
        }

        void displayDetails() {
            System.out.println("Patient ID: " + id);
            System.out.println("Name: " + firstName + " " + surname);
            System.out.println("Age: " + age);
            System.out.println("Gender: " + gender);
            System.out.println("Condition: " + condition);
            System.out.println("Category: " + category);
        }
    }

    static class Inpatient extends Patient {
        String wardNumber, bedNumber;

        Inpatient(String id, String firstName, String surname, int age,
                  String gender, String condition) {
            super(id, firstName, surname, age, gender, condition,
                    Category.INPATIENT);
            wardNumber = "Not Assigned";
            bedNumber = "Not Assigned";
        }

        @Override
        void displayDetails() {
            super.displayDetails();
            System.out.println("Ward: " + wardNumber);
            System.out.println("Bed: " + bedNumber);
        }
    }

    static class Bed {
        String id;
        boolean occupied;
        String patientId;

        Bed(String id) {
            this.id = id;
            occupied = false;
            patientId = "";
        }
    }

    public static void main(String[] args) {

        initializeBeds();
        int choice;

        do {
            System.out.println("\n===== MEDCARE HOSPITAL =====");
            System.out.println("1. Register Patient");
            System.out.println("2. Search Patient");
            System.out.println("3. Update Patient");
            System.out.println("4. Delete Patient");
            System.out.println("5. Display All Patients");
            System.out.println("6. Allocate Bed");
            System.out.println("7. Release Bed");
            System.out.println("8. Display Available Beds");
            System.out.println("9. Display Occupied Beds");
            System.out.println("10. Generate Reports");
            System.out.println("11. Sort Patients");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = Integer.parseInt(input.nextLine());

            switch (choice) {
                case 1 -> registerPatient();
                case 2 -> searchPatient();
                case 3 -> updatePatient();
                case 4 -> deletePatient();
                case 5 -> displayPatients();
                case 6 -> allocateBed();
                case 7 -> releaseBed();
                case 8 -> displayAvailableBeds();
                case 9 -> displayOccupiedBeds();
                case 10 -> reports();
                case 11 -> sortPatients();
                case 0 -> System.out.println("Goodbye.");
                default -> System.out.println("Invalid choice.");
            }

        } while (choice != 0);
    }

    static void initializeBeds() {
        for (int i = 0; i < 20; i++)
            beds[i] = new Bed(String.format("B%02d", i + 1));
    }

    static Patient findPatient(String id) {
        for (Patient p : patients)
            if (p.id.equalsIgnoreCase(id))
                return p;
        return null;
    }

    static Bed findBed(String id) {
        for (Bed b : beds)
            if (b.id.equalsIgnoreCase(id))
                return b;
        return null;
    }

    static void registerPatient() {

        System.out.print("Patient ID: ");
        String id = input.nextLine();

        if (findPatient(id) != null) {
            System.out.println("Patient ID already exists.");
            return;
        }

        System.out.print("First Name: ");
        String first = input.nextLine();

        System.out.print("Surname: ");
        String surname = input.nextLine();

        System.out.print("Age: ");
        int age = Integer.parseInt(input.nextLine());

        System.out.print("Gender: ");
        String gender = input.nextLine();

        System.out.print("Medical Condition: ");
        String condition = input.nextLine();

        System.out.println("1. Inpatient");
        System.out.println("2. Outpatient");
        System.out.println("3. Emergency");
        System.out.print("Category: ");

        int c = Integer.parseInt(input.nextLine());

        if (c == 1)
            patients.add(new Inpatient(id, first, surname, age,
                    gender, condition));
        else {
            Category cat = c == 2 ? Category.OUTPATIENT :
                    Category.EMERGENCY;
            patients.add(new Patient(id, first, surname, age,
                    gender, condition, cat));
        }

        System.out.println("Patient registered successfully.");
    }

    static void searchPatient() {

        System.out.print("Patient ID: ");
        Patient p = findPatient(input.nextLine());

        if (p == null)
            System.out.println("Patient not found.");
        else
            p.displayDetails();
    }

    static void updatePatient() {

        System.out.print("Patient ID: ");
        Patient p = findPatient(input.nextLine());

        if (p == null) {
            System.out.println("Patient not found.");
            return;
        }

        System.out.print("First Name: ");
        p.firstName = input.nextLine();

        System.out.print("Surname: ");
        p.surname = input.nextLine();

        System.out.print("Age: ");
        p.age = Integer.parseInt(input.nextLine());

        System.out.print("Gender: ");
        p.gender = input.nextLine();

        System.out.print("Condition: ");
        p.condition = input.nextLine();

        System.out.println("Patient updated.");
    }

    static void deletePatient() {

        System.out.print("Patient ID: ");
        String id = input.nextLine();

        Patient p = findPatient(id);

        if (p == null) {
            System.out.println("Patient not found.");
            return;
        }

        for (Bed b : beds)
            if (b.patientId.equals(id)) {
                b.occupied = false;
                b.patientId = "";
            }

        patients.remove(p);
        System.out.println("Patient deleted.");
    }

    static void displayPatients() {

        if (patients.isEmpty()) {
            System.out.println("No registered patients.");
            return;
        }

        for (Patient p : patients) {
            System.out.println("--------------------");
            p.displayDetails();
        }
    }

    static void allocateBed() {

        System.out.print("Patient ID: ");
        Patient p = findPatient(input.nextLine());

        if (!(p instanceof Inpatient)) {
            System.out.println("Only Inpatients can receive beds.");
            return;
        }

        Inpatient in = (Inpatient) p;

        if (!in.bedNumber.equals("Not Assigned")) {
            System.out.println("Patient already has a bed.");
            return;
        }

        System.out.print("Bed ID: ");
        Bed b = findBed(input.nextLine());

        if (b == null || b.occupied) {
            System.out.println("Bed is unavailable.");
            return;
        }

        b.occupied = true;
        b.patientId = p.id;
        in.wardNumber = "Ward 1";
        in.bedNumber = b.id;

        System.out.println("Bed allocated successfully.");
    }

    static void releaseBed() {

        System.out.print("Bed ID: ");
        Bed b = findBed(input.nextLine());

        if (b == null || !b.occupied) {
            System.out.println("Bed is not occupied.");
            return;
        }

        Patient p = findPatient(b.patientId);

        if (p instanceof Inpatient in) {
            in.wardNumber = "Not Assigned";
            in.bedNumber = "Not Assigned";
        }

        b.occupied = false;
        b.patientId = "";

        System.out.println("Bed released.");
    }

    static void displayAvailableBeds() {

        System.out.println("\nAVAILABLE BEDS:");

        for (Bed b : beds)
            if (!b.occupied)
                System.out.println(b.id);
    }

    static void displayOccupiedBeds() {

        System.out.println("\nOCCUPIED BEDS:");

        for (Bed b : beds)
            if (b.occupied)
                System.out.println(b.id + " - Patient " + b.patientId);
    }

    static void reports() {

        int occupied = 0;

        for (Bed b : beds)
            if (b.occupied)
                occupied++;

        System.out.println("\n===== HOSPITAL REPORT =====");
        System.out.println("Registered Patients: " + patients.size());
        System.out.println("Available Beds: " + (20 - occupied));
        System.out.println("Occupied Beds: " + occupied);
        System.out.println("Ward Occupancy: "
                + (occupied * 100.0 / 20) + "%");
    }

    static void sortPatients() {

        System.out.println("1. Sort by Surname");
        System.out.println("2. Sort by Patient ID");
        System.out.print("Choice: ");

        int c = Integer.parseInt(input.nextLine());

        if (c == 1)
            patients.sort((a, b) ->
                    a.surname.compareToIgnoreCase(b.surname));
        else
            patients.sort((a, b) ->
                    a.id.compareToIgnoreCase(b.id));

        displayPatients();
    }
}
