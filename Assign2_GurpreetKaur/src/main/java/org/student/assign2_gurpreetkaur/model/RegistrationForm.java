package org.student.assign2_gurpreetkaur.model;
/**
 * Model class for Registration form
 * Contains all form fields with getters and setters
 * this represents the data structure for user registration
 * */
public class RegistrationForm {
    //private fields for form data
    private String username;
    private String password;
    private String retypePassword;
    private String mobileNumber;
    private String emailId;
    //Constructor
    public RegistrationForm() {
    }

    //Getter and Setter for username
    public String getUsername(){
        return username;
    }
    public void setUsername(String username){
        this.username = username;
    }

    //Getter and Setter for password
    public String getPassword(){
        return password;
    }
    public void setPassword(String password){
        this.password = password;
    }

    //Getter and Setter for retypePassword
    public String getRetypePassword(){
        return retypePassword;
    }
    public void setRetypePassword(String retypePassword){
        this.retypePassword = retypePassword;
    }

    //Getter and Setter for mobileNumber
    public String getMobileNumber(){
        return mobileNumber;
    }
    public void setMobileNumber(String mobileNumber){
        this.mobileNumber = mobileNumber;
    }

    //Getter and Setter for emailId
    public String getEmailId(){
        return emailId;
    }
    public void setEmailId(String emailId){
        this.emailId = emailId;
    }
}
