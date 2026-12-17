
package chatapp;

import java.util.Scanner;

public class ChatApp {

    
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);
        
        System.out.println("========================================");
        System.out.println("            Register Account ");
        System.out.println("========================================");
        
        System.out.print("Enter your first name: ");
        String firstName = kb.nextLine();
        
        System.out.print("Ente your last namae: ");
        String lastName = kb.nextLine();
        
        System.out.print("Enter your username: ");
        String username = kb.nextLine();
        
        System.out.print("Enter your password: ");
        String password = kb.nextLine();
        
        System.out.print("Enter your cell phone number (+27...): ");
        String cellphoneNumber = kb.nextLine();
        
        Login user = new Login(firstName, lastName, username, password, cellphoneNumber);
        
        System.out.println("\n================REgistartion=====================");
        
        System.out.println("Username: " 
                + (user.checkUserName()
                ? "Username successfully captured." 
                : "Username is not correctly formatted, please ensure that your username contains an underscore and doesn't have more than 5 charecters in length"));
        
        System.out.println("Password: " 
                + (user.checkPasswordComplexity()
                ? "Password successfully captured."
                : "Password is not correctly formatted, please ensure that it has at least 8 characteres, a capital letter, a number, and a special character"));
        
        System.out.println("Cell Phone Number: "
                + (user.checkCellPhoneNumber()
                ? "Cellphone number successfully added."
                : "Cellphone number incorrectly formatted or doesn't contain the international code."));
        
        System.out.println("\n" + user.registerUser());
        
        if(user.registerUser().startsWith("Username, password")) {
            
            System.out.println("\n=======Login========");
            
            System.out.print("Enter username: ");
            String loginUsername = kb.nextLine();
            
            System.out.print("Enter password: ");
            String loginPassword = kb.nextLine();
            
            user.loginUser(loginUsername, loginPassword);
            System.out.println(user.returnLoginStatus());
        }
        kb.close();
    }    
}
