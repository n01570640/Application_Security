package org.student.assign2_gurpreetkaur.controller;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.student.assign2_gurpreetkaur.dao.RegistrationDao;
import org.student.assign2_gurpreetkaur.model.RegistrationForm;

import java.io.IOException;

/**
 * RegistrationServlet - Controller
 * This servlet handles form submissions from RegistrationPage.jsp
 * Performs validation and sends response back to user
 */
//@WebServlet annotation maps this servlet to a URL
@WebServlet("/register")
public class RegistrationServlet extends HttpServlet {
    /**
     * doPost() handles HTTP POST requests (form submissions)
     * POST request because we are sending sensitive data (password)
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        //Get form data from request
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String retypePassword = request.getParameter("retypePassword");
        String mobileNumber = request.getParameter("mobileNumber");
        String emailId = request.getParameter("emailId");

        //Error mesages for each field
        String retypePasswordError = null;

        //Create RegistrationForm object to store data
        RegistrationForm form = new RegistrationForm();
        form.setUsername(username);
        form.setPassword(password);
        form.setRetypePassword(retypePassword);
        form.setMobileNumber(mobileNumber);
        form.setEmailId(emailId);

        //Retype Password validation - Passwords must match
        if (form.getRetypePassword() == null || form.getRetypePassword().trim().isEmpty()) {
            retypePasswordError = "Please retype your password";
        } else if (!form.getPassword().equals(form.getRetypePassword())) {
            retypePasswordError = "Passwords do not match - Please Enter Correct Password";
        }

        //Check if there are errors
        if (retypePasswordError != null) {
            //has error - forward back to JSP with error message
            request.setAttribute("retypePasswordError", retypePasswordError);

            //Preserve user input - so form repopulates
            request.setAttribute("username", username);
            request.setAttribute("password", password);
            request.setAttribute("retypePassword", retypePassword);
            request.setAttribute("mobileNumber", mobileNumber);
            request.setAttribute("emailId", emailId);

            //Forward back to same page
            request.getRequestDispatcher("RegistrationPage.jsp").forward(request, response);

        } else {
            //No error - insert user into database using DAO
            try {
                RegistrationDao dao = new RegistrationDao();
                int result = dao.registerUser(form);

                if (result > 0) {
                    //Insert successful message
                    request.setAttribute("successMessage", "Registration Successful! Welcome, "
                            + username + "!");
                } else {
                    //Insert failed
                    request.setAttribute("successMessage", "Registration Failed - Please try again.");
                }
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
                request.setAttribute("successMessage", "Registration Failed - Database connection error.");
            }
            //Not preserving input - form will be cleared
            //Just forward to JSP without setting form attributes
            request.getRequestDispatcher("RegistrationPage.jsp").forward(request, response);
        }

    }
}
