
package com.techforge.jdbc;
import java.sql.*;
import java.math.BigDecimal;

/** DAO class: all SQL operations for the courses table. */
public class CourseDAO {

    public void displayAll() {
        String sql = "SELECT course_id, course_name, fee, class_name, description FROM course ORDER BY course_id";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.printf("%-12s %-22s %-12s %-18s %-30s%n",
                    "COURSE ID", "COURSE NAME", "FEE", "CLASS NAME", "DESCRIPTION");

            while (rs.next()) {
                System.out.printf("%-12d %-22s %-12s %-18s %-30s%n",
                        rs.getInt("course_id"),
                        rs.getString("course_name"),
                        rs.getBigDecimal("fee"),
                        rs.getString("class_name"),
                        rs.getString("description"));
            }

        } catch (SQLException e) {
            StudentDAO.error(e);
        }
    }

    public void add(int id, String name, double fee, String className, String description) {
        String sql = "INSERT INTO course(course_id, course_name, fee, class_name, description) VALUES(?,?,?,?,?)";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setBigDecimal(3, BigDecimal.valueOf(fee));
            ps.setString(4, className);
            ps.setString(5, description);

            System.out.println(ps.executeUpdate() + " course row(s) inserted.");

        } catch (SQLException e) {
            StudentDAO.error(e);
        }
    }

    public void updateFee(int id, double fee) {
        String sql = "UPDATE course SET fee=? WHERE course_id=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setBigDecimal(1, BigDecimal.valueOf(fee));
            ps.setInt(2, id);

            System.out.println(ps.executeUpdate() + " course row(s) updated.");

        } catch (SQLException e) {
            StudentDAO.error(e);
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM course WHERE course_id=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            System.out.println(ps.executeUpdate() + " course row(s) deleted.");

        } catch (SQLException e) {
            StudentDAO.error(e);
        }
    }
}
