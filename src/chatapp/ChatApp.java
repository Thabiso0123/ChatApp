/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package chatapp;

/**
 *
 * @author snowk
 */
import java.util.*;
import javax.swing.*;
public class ChatApp {

    /**
     * @param args the command line arguments
     */
    //======================================================================================================================================================    
    public static void main(String[] args) {
        
    Scanner scanner = new Scanner(System.in);
    Login acc1 = new Login();
    
    while(true){
        acc1.username = JOptionPane.showInputDialog(null, "Enter username: ");
        if(acc1.checkUserName()){
            JOptionPane.showMessageDialog(null," Username succefully captured.");
            break;
        }else{
            JOptionPane.showMessageDialog(null," Username is not correctly formatted, please ensure username contains an underscore and no more than five characters in length. "); 
        }
    }
    while(true){
        acc1.password = JOptionPane.showInputDialog(null, " Enter password: ");
        if(acc1.checkPasswordComplexity()){
            JOptionPane.showMessageDialog(null, " Password successfully captured. ");
            break;
        }else{
            JOptionPane.showMessageDialog(null, " Password is not correctly formatted, please ensure password contains a capital letter, a number, a special character and no less than eight characters in length. ");  
        }
    }
    while(true){
        acc1.phoneNum = JOptionPane.showInputDialog(null, " Enter phone number: ");
        if(acc1.checkPhoneNumber()){
            JOptionPane.showMessageDialog(null, "Cellphone number successfully added. ");
            break;
        }else{
            JOptionPane.showMessageDialog(null, " Cellphone incorrectly formatted or does not contain international code.");
        }
    }
    acc1.registerUser();
    acc1.loginUser();
    acc1.returnLoginStatus();
    
    Message acc2 = new Message();
    acc2.runMessages();
}
//======================================================================================================================================================
}   
    
    

