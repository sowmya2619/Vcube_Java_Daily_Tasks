package com.logicalstatements.ifelse.poc;


import java.util.Scanner;

public class CollegeComplaintBox {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("COLLEGE COMPLAINT BOX SYSTEM");
        // Step 1: Student Registration
        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        System.out.print("Enter roll number: ");
        int rollNumber = sc.nextInt();

        if (rollNumber > 0) {

            System.out.print("Enter department (1-CSE, 2-ECE, 3-EEE, 4-MECH): ");
            int department = sc.nextInt();

            if (department >= 1 && department <= 4) {

                String deptName = "";

                if (department == 1) {
                    deptName = "CSE";
                } else if (department == 2) {
                    deptName = "ECE";
                } else if (department == 3) {
                    deptName = "EEE";
                } else {
                    deptName = "MECH";
                }

                System.out.println("\nStudent registration successful!");

                // Step 2: Complaint Category

                System.out.println("\nSelect Complaint Category:");
                System.out.println("1. Classroom");
                System.out.println("2. Faculty");
                System.out.println("3. Laboratory");
                System.out.println("4. Hostel");
                System.out.println("5. Drinking Water");

                System.out.print("Enter category: ");
                int category = sc.nextInt();

                if (category >= 1 && category <= 5) {

                    String categoryName = "";

                    if (category == 1) {
                        categoryName = "Classroom";
                    } else if (category == 2) {
                        categoryName = "Faculty";
                    } else if (category == 3) {
                        categoryName = "Laboratory";
                    } else if (category == 4) {
                        categoryName = "Hostel";
                    } else {
                        categoryName = "Drinking Water";
                    }

                    // Step 3: Hostel Validation

                    boolean eligible = true;

                    if (category == 4) {

                        System.out.print("Are you a hostel resident? (true/false): ");
                        boolean hostelStudent = sc.nextBoolean();

                        if (hostelStudent) {
                            System.out.println("Hostel complaint accepted.");
                        } else {
                            eligible = false;
                            System.out.println("Only hostel residents can submit hostel complaints.");
                        }
                    }

                    if (eligible) {

                        // Step 4: Complaint Description

                        sc.nextLine();

                        System.out.print("Enter complaint description: ");
                        String description = sc.nextLine();

                        if (!description.trim().isEmpty()) {

                            // Step 5: Complaint Priority

                            System.out.println("\nSelect Priority:");
                            System.out.println("1. Low");
                            System.out.println("2. Medium");
                            System.out.println("3. High");
                            System.out.println("4. Emergency");

                            System.out.print("Enter priority: ");
                            int priority = sc.nextInt();

                            if (priority >= 1 && priority <= 4) {

                                String priorityName = "";

                                if (priority == 1) {
                                    priorityName = "Low";
                                } else if (priority == 2) {
                                    priorityName = "Medium";
                                } else if (priority == 3) {
                                    priorityName = "High";
                                } else {
                                    priorityName = "Emergency";
                                }

                                // Step 6: Complaint Submission

                                System.out.println("\n==================================");
                                System.out.println("   COMPLAINT SUBMITTED");
                                System.out.println("==================================");

                                System.out.println("Student Name : " + name);
                                System.out.println("Roll Number  : " + rollNumber);
                                System.out.println("Department   : " + deptName);
                                System.out.println("Category     : " + categoryName);
                                System.out.println("Description  : " + description);
                                System.out.println("Priority     : " + priorityName);

                                int complaintId = 1001;

                                System.out.println("Complaint ID : " + complaintId);
                                System.out.println("Status       : Pending");

                                // Step 7: Admin Login

                                System.out.println("\n===== ADMIN LOGIN =====");

                                sc.nextLine();

                                System.out.print("Enter admin username: ");
                                String username = sc.nextLine();

                                System.out.print("Enter admin password: ");
                                String password = sc.nextLine();

                                if (username.equals("admin") &&
                                    password.equals("admin123")) {

                                    System.out.println("\nAdmin login successful!");

                                    // Step 8: Admin Complaint Review

                                    System.out.println("\nComplaint Details:");
                                    System.out.println("Complaint ID: " + complaintId);
                                    System.out.println("Category: " + categoryName);
                                    System.out.println("Priority: " + priorityName);

                                    System.out.println("\nUpdate Complaint Status:");
                                    System.out.println("1. Pending");
                                    System.out.println("2. In Progress");
                                    System.out.println("3. Resolved");
                                    System.out.println("4. Rejected");

                                    System.out.print("Select status: ");
                                    int status = sc.nextInt();

                                    if (status >= 1 && status <= 4) {

                                        String statusName = "";

                                        if (status == 1) {
                                            statusName = "Pending";
                                        } else if (status == 2) {
                                            statusName = "In Progress";
                                        } else if (status == 3) {
                                            statusName = "Resolved";
                                        } else {
                                            statusName = "Rejected";
                                        }

                                        if (status == 3 || status == 4) {

                                            sc.nextLine();

                                            System.out.print("Enter resolution/rejection remarks: ");
                                            String remarks = sc.nextLine();

                                            if (!remarks.trim().isEmpty()) {

                                                System.out.println("\n===== FINAL COMPLAINT REPORT =====");
                                                System.out.println("Complaint ID : " + complaintId);
                                                System.out.println("Student      : " + name);
                                                System.out.println("Category     : " + categoryName);
                                                System.out.println("Priority     : " + priorityName);
                                                System.out.println("Status       : " + statusName);
                                                System.out.println("Remarks      : " + remarks);

                                            } else {
                                                System.out.println("Remarks cannot be empty.");
                                            }

                                        } else {

                                            System.out.println("Complaint status updated to: " + statusName);

                                        }

                                    } else {
                                        System.out.println("Invalid status selection.");
                                    }

                                } else {
                                    System.out.println("Invalid admin credentials!");
                                    System.out.println("Complaint remains Pending.");
                                }

                            } else {
                                System.out.println("Invalid priority.");
                            }

                        } else {
                            System.out.println("Complaint description cannot be empty.");
                        }
                    }

                } else {
                    System.out.println("Invalid complaint category.");
                }

            } else {
                System.out.println("Invalid department.");
            }

        } else {
            System.out.println("Invalid roll number.");
        }

        sc.close();
    }
}
