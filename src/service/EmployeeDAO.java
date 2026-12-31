package service;

import database.DatabaseConnection;
import java.sql.*;

public class EmployeeDAO {

    public void addEmployee(int id, String name, double salary) {

        String sql = "INSERT INTO employees (id, name, salary) VALUES (?, ?, ?)";

        try (
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setDouble(3, salary);

            int rows = ps.executeUpdate();

            System.out.println(rows + " employee added successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateEmployee(int id, String name, double salary) {

        String sql = "UPDATE employees SET name = ?, salary = ? WHERE id = ?";

        try (
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, name);
            ps.setDouble(2, salary);
            ps.setInt(3, id);

            int rows = ps.executeUpdate();
            if (rows == 0) {
                System.out.println("No employee found with ID: " + id);
            } else {
                System.out.println(rows + " employee updated successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteEmployee(int id) {

        String sql = "DELETE FROM employees WHERE id = ?";

        try (
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();
            if (rows == 0) {
                System.out.println("No employee found with ID: " + id);
            } else {
                System.out.println(rows + " employee deleted successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void displayEmployees() {

        String sql = "SELECT * FROM employees";

        try (
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
        ) {
            if (!rs.isBeforeFirst()) {
                System.out.println("No employees found.");
                return;
            }
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                double salary = rs.getDouble("salary");

                System.out.println("ID: " + id + ", Name: " + name + ", Salary: " + salary);
            }
            

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}