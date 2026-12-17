
package chatapp;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class LoginTest {
    
  //Test for checking if the username is formated correctly or incorrectly
    @Test
    public void checkUserNameFormat(){
        Login user= new Login("Lionsin", "Escanor", "LSE_1", "Lion$1nEscanor", "+27123456789");
        assertTrue(user.checkUserName());
        
        Login invalidUser = new Login("Lionsin", "Escanor", "SinOfPride", "Lion$1nEscanor", "+27123456789");
        assertFalse(invalidUser.checkUserName());
    }
    
    //Tests for checking if the passwords are in a valid or invalid format
    @Test
    public void checkPasswordComplexityFormats(){
        Login user = new Login("Lionsin", "Mphahlele", "L_SM7", "L!0nsinMph", "+27987456321");
        assertTrue(user.checkPasswordComplexity());
        
        Login invalidUser = new Login("Lionsin", "Mphahlele", "L_SM7", "Lion", "+27987456321");
        assertFalse(invalidUser.checkPasswordComplexity());
    }
    
    //Tests for checking if the cellphone number formats are in a valid or invalid format
    @Test
    public void checkCellPhoneNumberFormatValidity(){
        Login user = new Login("Kakashi", "Uchiha", "_K7", "K@k@$h1Uch1ha", "+27201896312");
        assertTrue(user.checkUserName());
        
        Login invalidUser = new Login("Kakashi", "Uchiha", "_K7", "K@k@$h1Uch1ha", "012345678910");
        assertFalse(invalidUser.checkCellPhoneNumber());
    }
    
    
    //Test for checking if the user registered successfully
    @Test
    public void didUserRegister(){
        Login user = new Login("Kakashi", "Hatake", "_KH7", "K@kas#1Uchiha", "+27741258963");
        assertEquals("Username, password and cellphone number successfully captured. User registered successfully",
        user.registerUser());
    }
    
    //Test for checking successful registration
    @Test
    public void testSuccessfulLogins(){
        Login user = new Login("Monkey", "D Luffy", "MDL_5", "K1ngOfTh3P!rates", "+27357412896");
        user.registerUser();
        assertTrue(user.loginUser("MDL_5", "K1ngOfTh3P!rates"));
    }
    
    @Test
    public void testUnsuccessfulLogin(){
        Login user = new Login("Monkey", "D Luffy", "MDL_5", "K1ngOfTh3P!rates", "+27357412896");
        user.registerUser();
        assertFalse(user.loginUser("wrong", "password"));
    }
    
    //Tests for returning login statuses
    @Test
    public void testReturnLoginStatus(){
        Login user = new Login("Big", "H", "H_19", "B1gMhl0g!z", "+27412587963");
        user.registerUser();
        user.loginUser("H_19", "B1gMhl0g!z");
        assertEquals("Welcome Great Lord Hlogonofatso Mphahlele, it is great to see you again.", user.returnLoginStatus());
    }
}
