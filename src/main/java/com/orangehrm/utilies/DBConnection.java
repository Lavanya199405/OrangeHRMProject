package com.orangehrm.utilies;

import java.sql.*;
import java.util.HashMap;
import java.util.Map;

public class DBConnection {

    private static final String DB_URL="jdbc:mysql://localhost:3306/orangehrm";
    private static final String DB_USERNAME="root";
    private static final String DB_PASSWORD="";

    public static Connection getDBConnection(){
        try {
            System.out.println("starting DB connection...");
            Connection conn= DriverManager.getConnection(DB_URL, DB_USERNAME,DB_PASSWORD);
            System.out.println("DB connection is successfull...");
            return conn;
        } catch (SQLException e) {
            System.out.println("Error while establishing DB connection...");
            return null;
        }
    }

    //Get employee details from DB and store it in a map
    public static Map<String,String> getEmployeedetails(String employee_id) {
        String query = "SELECT emp_firstname,emp_middle_name,emp_lastname FROM `hs_hr_employee` WHERE employee_id=" + employee_id + ";";
        Map<String, String> employeeDetails = new HashMap<>();
        try (Connection conn = getDBConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            System.out.println("Executing query..." + query);
            if (rs.next()) {
                String firstName = rs.getString("emp_firstname");
                String empMiddleName = rs.getString("emp_middle_name");
                String empLastName = rs.getString("emp_lastname");
                employeeDetails.put("firstname", firstName);
                employeeDetails.put("empMiddleName", empMiddleName != null ? empMiddleName : "");
                employeeDetails.put("empLastName", empLastName);
                System.out.println("Query executed successfully");
                System.out.println("Employee data fetched");
            } else {
                System.out.println("Employee data not found");

            }


        } catch (Exception e) {
            System.out.println("Error while excuting query");
            e.printStackTrace();
        }
        return employeeDetails;
    }}


