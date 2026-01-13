package org.example.Service;

import org.example.db.DBConnection;

import java.sql.*;

public class EmployeeService {

    // GET /employees
    public static void getAllEmployees() {
        try (Connection con = DBConnection.getConnection()) {
            assert con != null;
            try (Statement st = con.createStatement()) {

                ResultSet rs = st.executeQuery("SELECT * FROM employees");

                while (rs.next()) {
                    System.out.println(
                            rs.getInt("emp_id") + " " +
                                    rs.getString("emp_name") + " " +
                                    rs.getDouble("salary")
                    );
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // GET /employee/:id
    public static void getEmployeeById(int id) {
        try (Connection con = DBConnection.getConnection()) {
            assert con != null;
            try (PreparedStatement ps =
                         con.prepareStatement("SELECT * FROM employees WHERE emp_id=?")) {

                ps.setInt(1, id);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    System.out.println(rs.getString("emp_name"));
                } else {
                    System.out.println("Employee not found");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // POST /employee
    public static void addEmployee(int id, String name, String email, int dept, double salary) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(
                             "INSERT INTO employees(emp_id, emp_name, email, dept_id, salary) VALUES (?, ?, ?, ?, ?)")) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, email);
            ps.setInt(4, dept);
            ps.setDouble(5, salary);

            ps.executeUpdate();
            System.out.println("Employee added");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // PUT /employee/:id
    public static void updateSalary(int id, double salary) {
        try (Connection con = DBConnection.getConnection()) {
            assert con != null;
            try (PreparedStatement ps =
                         con.prepareStatement("UPDATE employees SET salary=? WHERE emp_id=?")) {

                ps.setDouble(1, salary);
                ps.setInt(2, id);
                ps.executeUpdate();

                System.out.println("Employee updated");

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE /employee/:id
    public static void deleteEmployee(int id) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                     con.prepareStatement("DELETE FROM employees WHERE emp_id=?")) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Employee deleted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
