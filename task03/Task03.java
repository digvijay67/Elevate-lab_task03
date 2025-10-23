package task03;

import java.sql.*;
import java.util.Scanner;

public class Task03 {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/Elevate_labTask_03";
        String user = "root";
        String password = "Root";

        Scanner sc = new Scanner(System.in);

        try {
                   /// jdbc is connect to database from 6 operation
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);

            boolean exit = false;

            while (!exit) {
                System.out.println("\n===== Writing Basic SELECT Queries =====");
                System.out.println("1. Insert Employee Details");
                System.out.println("2. WHERE Operation");
                System.out.println("3. AND Operation");
                System.out.println("4. OR Operation");
                System.out.println("5. LIKE Operation");
                System.out.println("6. BETWEEN Operation");
                System.out.println("7. Exit");
                System.out.print("Choose an option: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter Employee ID: ");
                        int emp_id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Employee Name: ");
                        String emp_name = sc.nextLine();

                        System.out.print("Enter Employee Department: ");
                        String emp_department = sc.nextLine();

                        System.out.print("Enter Employee Salary: ");
                        int emp_salary = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Employee Hire Date (YYYY-MM-DD): ");
                        String hireDateStr = sc.nextLine();
                        java.sql.Date emmhire_date = java.sql.Date.valueOf(hireDateStr);

                        System.out.print("Enter Employee City: ");
                        String emp_city = sc.nextLine();

                        String insertSQL = "INSERT INTO Employee (emp_id, emp_name, emp_department, emp_salary, emmhire_date, emp_city) VALUES (?, ?, ?, ?, ?, ?)";
                        PreparedStatement pstmtInsert = con.prepareStatement(insertSQL);
                        pstmtInsert.setInt(1, emp_id);
                        pstmtInsert.setString(2, emp_name);
                        pstmtInsert.setString(3, emp_department);
                        pstmtInsert.setInt(4, emp_salary);
                        pstmtInsert.setDate(5, emmhire_date);
                        pstmtInsert.setString(6, emp_city);

                        pstmtInsert.executeUpdate();
                        System.out.println(" Employee inserted successfully!");
                        break;
                    case 2:
                        System.out.print("Enter Department to view employees: ");
                        String dept = sc.nextLine();

                        String whereSQL = "SELECT * FROM Employee WHERE emp_department = ?";
                        PreparedStatement pstmtWhere = con.prepareStatement(whereSQL);
                        pstmtWhere.setString(1, dept);
                        ResultSet rsWhere = pstmtWhere.executeQuery();

                        System.out.println("\nemp_id | emp_name | emp_department | emp_salary | emmhire_date | emp_city");
                        System.out.println("--------------------------------------------------------------------------");
                        while (rsWhere.next()) {
                            System.out.println(rsWhere.getInt("emp_id") + " | "
                                    + rsWhere.getString("emp_name") + " | "
                                    + rsWhere.getString("emp_department") + " | "
                                    + rsWhere.getInt("emp_salary") + " | "
                                    + rsWhere.getDate("emmhire_date") + " | "
                                    + rsWhere.getString("emp_city"));
                        }
                        break;
                    case 3:
                        System.out.print("Enter Department: ");
                        String deptAnd = sc.nextLine();
                        System.out.print("Enter minimum Salary: ");
                        int minSalary = sc.nextInt();
                        sc.nextLine();

                        String andSQL = "SELECT * FROM Employee WHERE emp_department = ? AND emp_salary > ?";
                        PreparedStatement pstmtAnd = con.prepareStatement(andSQL);
                        pstmtAnd.setString(1, deptAnd);
                        pstmtAnd.setInt(2, minSalary);
                        ResultSet rsAnd = pstmtAnd.executeQuery();

                        System.out.println("\nEmployees in " + deptAnd + " earning more than " + minSalary + ":");
                        System.out.println("emp_id | emp_name | emp_salary");
                        System.out.println("----------------------------------");
                        while (rsAnd.next()) {
                            System.out.println(rsAnd.getInt("emp_id") + " | "
                                    + rsAnd.getString("emp_name") + " | "
                                    + rsAnd.getInt("emp_salary"));
                        }
                        break;
                    case 4:
                        System.out.print("Enter first Department: ");
                        String dept1 = sc.nextLine();
                        System.out.print("Enter second Department: ");
                        String dept2 = sc.nextLine();

                        String orSQL = "SELECT * FROM Employee WHERE emp_department = ? OR emp_department = ?";
                        PreparedStatement pstmtOr = con.prepareStatement(orSQL);
                        pstmtOr.setString(1, dept1);
                        pstmtOr.setString(2, dept2);
                        ResultSet rsOr = pstmtOr.executeQuery();

                        System.out.println("\nEmployees in " + dept1 + " OR " + dept2 + " department:");
                        System.out.println("emp_id | emp_name | emp_department");
                        System.out.println("----------------------------------");
                        while (rsOr.next()) {
                            System.out.println(rsOr.getInt("emp_id") + " | "
                                    + rsOr.getString("emp_name") + " | "
                                    + rsOr.getString("emp_department"));
                        }
                        break;
                    case 5:
                        System.out.print("Enter name pattern (e.g., J%): ");
                        String pattern = sc.nextLine();

                        String likeSQL = "SELECT * FROM Employee WHERE emp_name LIKE ?";
                        PreparedStatement pstmtLike = con.prepareStatement(likeSQL);
                        pstmtLike.setString(1, pattern);
                        ResultSet rsLike = pstmtLike.executeQuery();

                        System.out.println("\nEmployees whose name matches pattern " + pattern + ":");
                        System.out.println("emp_id | emp_name | emp_department");
                        System.out.println("----------------------------------");
                        while (rsLike.next()) {
                            System.out.println(rsLike.getInt("emp_id") + " | "
                                    + rsLike.getString("emp_name") + " | "
                                    + rsLike.getString("emp_department"));
                        }
                        break;
                    case 6:
                        System.out.print("Enter start date (YYYY-MM-DD): ");
                        String start = sc.nextLine();
                        System.out.print("Enter end date (YYYY-MM-DD): ");
                        String end = sc.nextLine();

                        String betweenSQL = "SELECT * FROM Employee WHERE emmhire_date BETWEEN ? AND ?";
                        PreparedStatement pstmtBetween = con.prepareStatement(betweenSQL);
                        pstmtBetween.setDate(1, java.sql.Date.valueOf(start));
                        pstmtBetween.setDate(2, java.sql.Date.valueOf(end));
                        ResultSet rsBetween = pstmtBetween.executeQuery();

                        System.out.println("\nEmployees hired between " + start + " and " + end + ":");
                        System.out.println("emp_id | emp_name | emmhire_date");
                        System.out.println("----------------------------------");
                        while (rsBetween.next()) {
                            System.out.println(rsBetween.getInt("emp_id") + " | "
                                    + rsBetween.getString("emp_name") + " | "
                                    + rsBetween.getDate("emmhire_date"));
                        }
                        break;
                    case 7:
                        exit = true;
                        System.out.println("Exiting program...");
                        break;

                    default:
                        System.out.println("Invalid option! Try again.");
                }
            }

            con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }

        sc.close();
    }
}