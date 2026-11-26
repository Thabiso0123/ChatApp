/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chatapp;

/**
 *
 * @author snowk
 */
import java.util.*;
import javax.swing.*;
public class Login {
    String username;
    String password;
    String phoneNum;
    
     //check methods: to check if user input meets criteria 
    public boolean checkUserName(){
        return username.contains("_") && username.length()<=5;
    }
    public boolean checkPasswordComplexity(){
        boolean hasUpperCase = false;
        boolean hasLowerCase = false;
        boolean hasDigit = false;
        boolean hasSpecialChar = false;
        boolean PasswordLen = password.length()>=8;
        // Loop through every character in the password
        for(int i = 0; i < password.length();i++){
            char c = password.charAt(i); //Get the current character
            if(Character.isUpperCase(c)){
                hasUpperCase = true;
            }else if(Character.isLowerCase(c)){
                hasLowerCase = true;
            }else if (Character.isDigit(c)){
                hasDigit = true;
            }else{
                hasSpecialChar = true;
            }
        }
        return hasUpperCase && hasLowerCase && hasDigit && hasSpecialChar && PasswordLen;
    }
//======================================================================================================================================================    
    public boolean checkPhoneNumber(){
        return phoneNum.startsWith("+27") && phoneNum.length() <= 13;
        }
//======================================================================================================================================================
    //register and login methods
    public String registerUser(){
        boolean UserName = checkUserName();
        boolean Password = checkPasswordComplexity();
        
        while(true){
        if(UserName && Password){
            JOptionPane.showMessageDialog(null, "=====REGISTRATION COMPLETE===== ");
            JOptionPane.showMessageDialog(null, "\nUsername succefully captured. ");
            JOptionPane.showMessageDialog(null, "\nPassword successfully captured. ");
            JOptionPane.showMessageDialog(null, "\nCellphone number successfully added. ");
            return "Registration Successful";// code exits with success
        }else{
            JOptionPane.showMessageDialog(null, "Username or password is not correctly formatted.Please try again. ");
        }
    }
}
//======================================================================================================================================================    
    public boolean loginUser(){
    Scanner scanner = new Scanner(System.in);
        JOptionPane.showMessageDialog(null, "==========LOGIN========== ");
        
        while(true){
        String SavedUsername = JOptionPane.showInputDialog(null, "Enter username: ");
        String SavedPassword = JOptionPane.showInputDialog(null, "Enter password ");
        
        if(username.equals(SavedUsername) && password.equals(SavedPassword)){ //compares the input to the stored values
            JOptionPane.showMessageDialog(null, "Login successful");
            return true;
        }else{
            JOptionPane.showMessageDialog(null, "Incorrect username or password. Please try again.\n");
        }
      }
    }
//======================================================================================================================================================    
    public String returnLoginStatus() {
        Scanner scanner = new Scanner(System.in);

        String FirstName = JOptionPane.showInputDialog(null, "Enter first name: ");
        String LastName = JOptionPane.showInputDialog(null, "Enter last name: ");
            String message = "Welcome back " + FirstName + " " + LastName + ", it's great to see you again.";
            JOptionPane.showMessageDialog(null, message);
            
            return message;
    }
//======================================================================================================================================================    
}
