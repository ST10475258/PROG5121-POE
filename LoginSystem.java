/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package loginsystem;

import java.util.Scanner;

public class LoginSystem {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String firstName;
        String lastName;
        String username;
        String password;
        String phone;

        Login user;

        while (true) {

           
            System.out.print("Enter first name: ");
            firstName = input.nextLine();

            System.out.print("Enter last name: ");
            lastName = input.nextLine();

            System.out.print("Enter username: ");
            username = input.nextLine();

            System.out.print("Enter password: ");
            password = input.nextLine();

            System.out.print("Enter phone number (+27...): ");
            phone = input.nextLine();

        
            user = new Login(username, password, phone, firstName, lastName);

        
            String registerMessage = user.registerUser();
            System.out.println(registerMessage);

         
            if (registerMessage.equals("User successfully registered.")) {
                break;
            }

        
            System.out.println("Please try again.\n");
        }

    
        System.out.print("\nEnter username to login: ");
        String loginUser = input.nextLine();

        System.out.print("Enter password to login: ");
        String loginPass = input.nextLine();

        boolean success = user.loginUser(loginUser, loginPass);

        System.out.println(user.returnLoginStatus(success));

        input.close();
    }
}