
package com.logicalstatements.ifelse.poc;

import java.util.Scanner;

public class HospitalAppointmentandPatientManagementSystem {
	
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== HOSPITAL APPOINTMENT SYSTEM =====");

        // Step 1: Patient Registration

        System.out.println("Enter Patient Name:");
        String name = sc.nextLine();

        System.out.println("Enter Patient Age:");
        int age = sc.nextInt();

        if (age > 0 && age <= 100) {

            System.out.println("Patient registration successful!");

            // Step 2: Department Selection

            System.out.println("\nSelect Department:");
            System.out.println("1. Cardiology");
            System.out.println("2. Neurology");
            System.out.println("3. Orthopedics");
            System.out.println("4. General Medicine");

            int department = sc.nextInt();

            if (department >= 1 && department <= 4) {

                System.out.println("Department selected successfully!");

                // Step 3: Doctor Selection

                System.out.println("\nAvailable Doctors:");

                if (department == 1) {

                    System.out.println("1. Dr. Ravi - Cardiology");
                    System.out.println("2. Dr. Kumar - Cardiology");

                } else if (department == 2) {

                    System.out.println("1. Dr. Priya - Neurology");
                    System.out.println("2. Dr. Raj - Neurology");

                } else if (department == 3) {

                    System.out.println("1. Dr. Arun - Orthopedics");
                    System.out.println("2. Dr. Suresh - Orthopedics");

                } else {

                    System.out.println("1. Dr. Anitha - General Medicine");
                    System.out.println("2. Dr. Ramesh - General Medicine");

                }

                System.out.println("Select Doctor (1 or 2):");
                int doctor = sc.nextInt();

                if (doctor == 1 || doctor == 2) {

                    // Step 4: Doctor Availability

                    System.out.println("Is the selected doctor available? (true/false)");
                    boolean doctorAvailable = sc.nextBoolean();

                    if (doctorAvailable) {

                        System.out.println("Doctor is available!");

                        // Step 5: Appointment Type

                        System.out.println("\nSelect Appointment Type:");
                        System.out.println("1. Emergency");
                        System.out.println("2. Normal");

                        int appointmentType = sc.nextInt();

                        double consultationFee = 0;

                        if (appointmentType == 1) {

                            consultationFee = 1000;

                            System.out.println("Emergency appointment selected!");

                            if (age >= 60) {
                                consultationFee = consultationFee - 100;
                                System.out.println("Senior citizen discount applied!");
                            }

                        } else if (appointmentType == 2) {

                            consultationFee = 500;

                            System.out.println("Normal appointment selected!");

                            if (age >= 60) {
                                consultationFee = consultationFee - 50;
                                System.out.println("Senior citizen discount applied!");
                            }

                        } else {

                            System.out.println("Invalid appointment type!");

                        }

                        if (appointmentType == 1 ||
                            appointmentType == 2) {

                            // Step 6: Appointment Confirmation

                            System.out.println("\n===== APPOINTMENT CONFIRMED =====");

                            System.out.println("Patient Name : " + name);
                            System.out.println("Patient Age  : " + age);

                            System.out.println("Department   : " + department);
                            System.out.println("Doctor       : " + doctor);

                            System.out.println("Appointment Fee : ₹" + consultationFee);

                            System.out.println("Your appointment has been booked successfully!");

                            System.out.println("=================================");

                        }

                    } else {

                        System.out.println("Selected doctor is currently unavailable!");

                        System.out.println("Please select another doctor or another date.");

                    }

                } else {

                    System.out.println("Invalid doctor selection!");

                }

            } else {

                System.out.println("Invalid department selection!");

            }

        } else {

            System.out.println("Invalid patient age!");

        }

        sc.close();

    }
}
