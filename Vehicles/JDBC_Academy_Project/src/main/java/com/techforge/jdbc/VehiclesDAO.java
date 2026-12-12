
package com.techforge.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class VehiclesDAO {

    // 1. DISPLAY ALL VEHICLES
    public void displayAll() {

        String sql = "SELECT * FROM car_challan_details ORDER BY vehicle_id";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n========== VEHICLE RECORDS ==========");

            System.out.printf("%-8s %-12s %-20s %-10s %-18s %-12s %-12s %-20s %-15s%n",
                    "ID", "BRAND", "CHASSIS NO", "CHALLANS",
                    "CATEGORY", "CATEGORY AMT", "TOTAL AMT",
                    "OWNER NAME", "MOBILE NO");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.printf("%-8d %-12s %-20s %-10d %-18s %-12.2f %-12.2f %-20s %-15s%n",
                        rs.getInt("vehicle_id"),
                        rs.getString("brand"),
                        rs.getString("chassis_number"),
                        rs.getInt("total_no_of_challans"),
                        rs.getString("challan_category"),
                        rs.getDouble("challan_category_amount"),
                        rs.getDouble("total_amount"),
                        rs.getString("vehicle_owner_name"),
                        rs.getString("vehicle_owner_mobile_no"));
            }

            if (!found) {
                System.out.println("No vehicle records found.");
            }

        } catch (SQLException e) {
            System.out.println("Display Error: " + e.getMessage());
        }
    }


    // 2. ADD NEW VEHICLE
    public void add(int id, String brand, String chassisNumber,
                    int totalNoOfChallans, String challanCategory,
                    double challanCategoryAmount, double totalAmount,
                    String vehicleOwnerName, String vehicleOwnerMobileNo) {

        String sql = "INSERT INTO vehicles VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, brand);
            ps.setString(3, chassisNumber);
            ps.setInt(4, totalNoOfChallans);
            ps.setString(5, challanCategory);
            ps.setDouble(6, challanCategoryAmount);
            ps.setDouble(7, totalAmount);
            ps.setString(8, vehicleOwnerName);
            ps.setString(9, vehicleOwnerMobileNo);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Vehicle added successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Add Error: " + e.getMessage());
        }
    }


    // 3. UPDATE VEHICLE
    public void update(int id, String brand, String chassisNumber,
                       int totalNoOfChallans, String challanCategory,
                       double challanCategoryAmount, double totalAmount,
                       String vehicleOwnerName, String vehicleOwnerMobileNo) {

        String sql = "UPDATE vehicles SET brand=?, chassis_number=?, " +
                "total_no_of_challans=?, challan_category=?, " +
                "challan_category_amount=?, total_amount=?, " +
                "vehicle_owner_name=?, vehicle_owner_mobile_no=? " +
                "WHERE vehicle_id=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, brand);
            ps.setString(2, chassisNumber);
            ps.setInt(3, totalNoOfChallans);
            ps.setString(4, challanCategory);
            ps.setDouble(5, challanCategoryAmount);
            ps.setDouble(6, totalAmount);
            ps.setString(7, vehicleOwnerName);
            ps.setString(8, vehicleOwnerMobileNo);
            ps.setInt(9, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Vehicle updated successfully!");
            } else {
                System.out.println("Vehicle ID not found!");
            }

        } catch (SQLException e) {
            System.out.println("Update Error: " + e.getMessage());
        }
    }


    // 4. DELETE VEHICLE
    public void delete(int id) {

        String sql = "DELETE FROM vehicles WHERE vehicle_id=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Vehicle deleted successfully!");
            } else {
                System.out.println("Vehicle ID not found!");
            }

        } catch (SQLException e) {
            System.out.println("Delete Error: " + e.getMessage());
        }
    }
}
