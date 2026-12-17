
package chatapp;

import java.util.Scanner;

public class Login {
    
    private String firstName;
    private String lastName;
    private String username;
    private String password;
    private String cellPhoneNumber;
    private String registeredUsername;
    private String registeredPassword;
    private boolean successfulRegistration;
    private boolean loginStatus;
    
    
    public Login(String fisrtName, String lastName, String username, String Password, String cellPhoneNumber) {
    
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;
        this.cellPhoneNumber = cellPhoneNumber;
        this.successfulRegistration = false;
        this.loginStatus = false;
    }
    
    public boolean checkUserName() {
        return username.contains("_") && username.length() <= 5;
    }
    
    public boolean checkPasswordComplexity(){
        boolean hasACapitalLetter = false;
        boolean hasANumber = false;
        boolean hasASpecialCharecter = false;
        
        for(int i = 0; i < password.length(); i++) {
            char character = password.charAt(i);
            
            if (Character.isUpperCase(character)){
                hasACapitalLetter = true;
            }
            if(Character.isDigit(character)){
                hasANumber = true;
            }
            if(Character.isLetterOrDigit(character)){
                hasASpecialCharecter = true;
            }            
           
        }
         return password.length() >= 8 && hasACapitalLetter && hasANumber && hasASpecialCharecter;
    }
    
    public boolean checkCellPhoneNumber(){
        
        return cellPhoneNumber.matches("^\\+27[6-8][0-9]{8}$");
    }
    
    public String registerUser(){
        
        if(!checkUserName()){
            successfulRegistration = false;
            return "Username is not correctly formatted; please ensure that it contains an underscore and doesn't have more than 5 charecters.";
        }
        
        if(!checkPasswordComplexity()){
            successfulRegistration = false;
            return "Password is not formatted correctly; please ensure that your password contains at least 8 charecters, a capital letter, a number, and a special charecter.";
        }
        
        if(!checkCellPhoneNumber()){
            successfulRegistration = false;
            return "The cellphone number is incorrectly formatted or doesn't contain the international code";
        }
        registeredUsername = username;
        registeredPassword = password;
        successfulRegistration = true;
        
        return "Username password and cellphone number successfully captured. User registered successfully.";
    }
    
    public boolean loginUser(String enteredUsername, String enteredPassword) {
        
        loginStatus = successfulRegistration && enteredUsername.equals(registeredUsername) && enteredPassword.equals(registeredPassword);
    
        return loginStatus;
    }
    
    public String returnLoginStatus(){
        
        if(loginStatus) {
            return "Welcome " + firstName + " " + lastName + ", it is great to see you.";
        }
        
        return "Username or password incorrect. Please try Again.";
    }
}
