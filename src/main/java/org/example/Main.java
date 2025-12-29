package org.example;

import org.example.Hospital11.Patient;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static ArrayList<Patient> patients = new ArrayList<>();

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\nHospital Management System");
            System.out.println("1. Add Patient");
            System.out.println("2. Add Doctor");
            System.out.println("3. Schedule Appointment");
            System.out.println("4. View Patients");
            System.out.println("5. View Doctors");
            System.out.println("6. View Appointments");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            choice = in.nextInt();

            switch (choice) {
                case 1:
                    addPatient(in);
                    break;

                case 2:
                    addDoctor(in);
                    break;

                case 3:
                    scheduleAppointment(in);
                    break;

                case 4:
                    viewPatients();
                    break;

                case 5:
                    viewDoctors();
                    break;

                case 6:
                    viewAppointments();
                    break;

                case 0:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 0);

        in.close();
    }

    // ✅ FIXED — Scanner passed correctly, patient added to list
    private static void addPatient(Scanner in) {
        System.out.println("Enter Patient Name:");
        String name = in.next();

        System.out.println("Enter Patient Age:");
        int age = in.nextInt();

        System.out.println("Enter Patient Gender:");
        String gender = in.next();

        Patient patient = new Patient(name, gender, age);
        patients.add(patient);  // Correct way to add

        System.out.println("Patient added successfully!");
    }

    // ------------------- STUB METHODS BELOW ------------------------

    private static void addDoctor(Scanner in) {
        System.out.println("Add Doctor function to be implemented.");
    }

    private static void scheduleAppointment(Scanner in) {
        System.out.println("Schedule Appointment function to be implemented.");
    }

    private static void viewPatients() {
        if (patients.isEmpty()) {
            System.out.println("No patients found.");
            return;
        }

        System.out.println("\nList of Patients:");
        for (Patient p : patients) {
            System.out.println(p);
        }
    }

    private static void viewDoctors() {
        System.out.println("View Doctors function to be implemented.");
    }

    private static void viewAppointments() {
        System.out.println("View Appointments function to be implemented.");
    }
}
