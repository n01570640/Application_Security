package org.student.assign2_gurpreetkaur.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import  org.student.assign2_gurpreetkaur.model.RegistrationForm;

public class RegistrationDao  {

    // method for inserting values to db using prepared statement.
    public int registerUser(RegistrationForm form) throws ClassNotFoundException {

        // create SQL statement
        String INSERT_USER_SQL = "INSERT INTO register"
                + " (username, password, mobileNumber, emailId) VALUES"
                + " (?, ?, ?, ?);";

        int result = 0;
        Class.forName("com.mysql.cj.jdbc.Driver");

        //cpan368 is schema, cpan368_gurpreetkaur is db user
        try (Connection connection = DriverManager.getConnection("jdbc:mysql://192.168.56.10:3306/cpan368?useSSL=false&allowPublicKeyRetrieval=true", "cpan368_gurpreetKaur",
                "cssemester6")) {

            // prepared statements..
            PreparedStatement ps = connection.prepareStatement(INSERT_USER_SQL);
            ps.setString(1, form.getUsername());
            ps.setString(2, form.getPassword());
            ps.setString(3, form.getMobileNumber());
            ps.setString(4, form.getEmailId());

            System.out.println(ps);
            result = ps.executeUpdate();

        } catch (SQLException e) {
            printSQLException(e);
        }
        return result;
    }

    // Method for selecting values from db using prepared statement
    public List<RegistrationForm> getAllUsers() throws ClassNotFoundException {

        //Create SQL statement
        String SELECT_ALL_SQL = "SELECT * FROM register;";

        List<RegistrationForm> users = new ArrayList<>();
        Class.forName("com.mysql.cj.jdbc.Driver");

        //cpan368 is schema, cpan368_gurpreetkaur is db user
        try (Connection connection = DriverManager.getConnection("jdbc:mysql://192.168.56.10:3306/cpan368?useSSL=false&allowPublicKeyRetrieval=true", "cpan368_gurpreetKaur",
                "cssemester6")) {
            //Prepared statements
            PreparedStatement ps = connection.prepareStatement(SELECT_ALL_SQL);

            System.out.println(ps);
            ResultSet rs = ps.executeQuery(); //runs the SELECT query and returns the result

            //looping through result set
            while (rs.next()) {
                RegistrationForm form = new RegistrationForm();
                form.setUsername(rs.getString("username"));
                form.setPassword(rs.getString("password"));
                form.setMobileNumber(rs.getString("mobileNumber"));
                form.setEmailId(rs.getString("emailId"));
                users.add(form); //adds user to the array list
            }
        } catch (SQLException e) {
            printSQLException(e);
        }
        return users;
    }
    //Helper method to print SQL exceptions
    private void printSQLException(SQLException ex) {
        for (Throwable e : ex) {
            if (e instanceof SQLException) {

                e.printStackTrace(System.err);
                System.err.println("SQLState: " + ((SQLException) e).getSQLState());
                System.err.println("Error Code: " + ((SQLException) e).getErrorCode());
                System.err.println("Message: " + e.getMessage());
                Throwable t = ex.getCause();
                while (t != null) {
                    System.out.println("Cause: " + t);
                    t = t.getCause();

                }
            }

        }

    }
}


