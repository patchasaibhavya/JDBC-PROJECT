import java.sql.*;
import java.util.Scanner;

public class EmployeeManagement {

    static final String URL = "jdbc:mysql://localhost:3306/mits";
    static final String USER = "root";
    static final String PASSWORD = "root";

    static Scanner sc = new Scanner(System.in);
    static void addEmployee() {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {

            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Job Role: ");
            String jobrole = sc.nextLine();

            System.out.print("Enter Hire Date (yyyy-mm-dd): ");
            String hiredate = sc.nextLine();

            System.out.print("Enter Salary: ");
            double salary = sc.nextDouble();

            String sql = "INSERT INTO employee VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, jobrole);
            ps.setDate(4, Date.valueOf(hiredate));
            ps.setDouble(5, salary);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Employee Added Successfully");
            else
                System.out.println("Insertion Failed");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
    static void displayEmployees() {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM employee");
            System.out.printf("%-5s %-15s %-15s %-15s %-10s\n",
                    "ID", "NAME", "JOBROLE", "HIREDATE", "SALARY");

            while (rs.next()) {
                System.out.printf("%-5d %-15s %-15s %-15s %-10.2f\n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("jobrole"),
                        rs.getDate("hiredate"),
                        rs.getDouble("salary"));
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
    static void updateEmployee() {

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {

            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();

            System.out.print("Enter New Salary: ");
            double salary = sc.nextDouble();

            String sql = "UPDATE employee SET salary=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Updated Successfully");
            else
                System.out.println("Employee Not Found");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
    static void deleteEmployee() {

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {

            System.out.print("Enter Employee ID to Delete: ");
            int id = sc.nextInt();

            String sql = "DELETE FROM employee WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Deleted Successfully");
            else
                System.out.println("Employee Not Found");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
    static void searchEmployee() {

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {

            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();

            String sql = "SELECT * FROM employee WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\nEmployee Details");
                System.out.println("ID       : " + rs.getInt("id"));
                System.out.println("Name     : " + rs.getString("name"));
                System.out.println("Job Role : " + rs.getString("jobrole"));
                System.out.println("Hire Date: " + rs.getDate("hiredate"));
                System.out.println("Salary   : " + rs.getDouble("salary"));

            } else {
                System.out.println("Employee Not Found");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {

        while (true) {

            System.out.println("employee all details");
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Update Salary");
            System.out.println("4. Delete Employee");
            System.out.println("5. colunm record");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addEmployee();
                    break;

                case 2:
                    displayEmployees();
                    break;

                case 3:
                    updateEmployee();
                    break;

                case 4:
                    deleteEmployee();
                    break;

                case 5:
                    searchEmployee();
                    break;

                case 6:
                    System.out.println("exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}