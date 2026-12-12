
package com.techforge.jdbc;

import java.sql.Connection;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final VehiclesDAO vehicles = new VehiclesDAO();

    public static void main(String[] args) {

        // CHECK DATABASE CONNECTION
        try (Connection c = DBConnection.getConnection()) {

            System.out.println("Connected to database: " + c.getCatalog());

        } catch (Exception e) {

            System.out.println("Connection failed: " + e.getMessage());
            System.out.println("Check MySQL service, database and db.properties.");
            return;
        }

        boolean run = true;

        while (run) {

            System.out.println("\n===== VEHICLES CHALLAN DETAILS =====");
            System.out.println("1. Display vehicles");
            System.out.println("2. Add vehicle");
            System.out.println("3. Update vehicle information");
            System.out.println("4. Delete vehicle");
            System.out.println("5. Exit");

            int choice = readInt("Enter your choice: ");

            switch (choice) {

                // DISPLAY
                case 1 -> vehicles.displayAll();


                // ADD
                case 2 -> {

                    System.out.println("\n===== ADD NEW VEHICLE =====");

                    int id = readInt("Vehicle ID: ");
                    String brand = readText("Brand: ");
                    String chassisNumber = readText("Chassis Number: ");
                    int totalNoOfChallans = readInt("Total Number of Challans: ");
                    String challanCategory = readText("Challan Category: ");
                    double challanCategoryAmount = readDouble("Challan Category Amount: ");
                    double totalAmount = readDouble("Total Amount: ");
                    String vehicleOwnerName = readText("Vehicle Owner Name: ");
                    String vehicleOwnerMobileNo = readText("Vehicle Owner Mobile Number: ");

                    vehicles.add(
                            id,
                            brand,
                            chassisNumber,
                            totalNoOfChallans,
                            challanCategory,
                            challanCategoryAmount,
                            totalAmount,
                            vehicleOwnerName,
                            vehicleOwnerMobileNo
                    );
                }


                // UPDATE
                case 3 -> {

                    System.out.println("\n===== UPDATE VEHICLE =====");

                    int id = readInt("Enter Vehicle ID to update: ");

                    String brand = readText("New Brand: ");
                    String chassisNumber = readText("New Chassis Number: ");
                    int totalNoOfChallans = readInt("New Total Number of Challans: ");
                    String challanCategory = readText("New Challan Category: ");
                    double challanCategoryAmount = readDouble("New Challan Category Amount: ");
                    double totalAmount = readDouble("New Total Amount: ");
                    String vehicleOwnerName = readText("New Vehicle Owner Name: ");
                    String vehicleOwnerMobileNo = readText("New Vehicle Owner Mobile Number: ");

                    vehicles.update(
                            id,
                            brand,
                            chassisNumber,
                            totalNoOfChallans,
                            challanCategory,
                            challanCategoryAmount,
                            totalAmount,
                            vehicleOwnerName,
                            vehicleOwnerMobileNo
                    );
                }


                // DELETE
                case 4 -> {

                    System.out.println("\n===== DELETE VEHICLE =====");

                    int id = readInt("Enter Vehicle ID to delete: ");

                    vehicles.delete(id);
                }


                // EXIT
                case 5 -> {

                    run = false;

                    System.out.println("Thank you for using Vehicles Challan System!");
                }


                // INVALID CHOICE
                default -> System.out.println("Invalid choice! Please enter 1 to 5.");
            }
        }

        sc.close();
    }


    // READ INTEGER INPUT
    private static int readInt(String message) {

        System.out.print(message);

        return Integer.parseInt(sc.nextLine());
    }


    // READ DECIMAL INPUT
    private static double readDouble(String message) {

        System.out.print(message);

        return Double.parseDouble(sc.nextLine());
    }


    // READ STRING INPUT
    private static String readText(String message) {

        System.out.print(message);

        return sc.nextLine();
    }
}
