package views;

import dao.UserDAO;
import model.User;
import service.GenrateOTP;
import service.SendOTPService;
import service.UserService;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.sql.SQLException;
import java.util.Scanner;

public class Welcome {
    public void welcomeScreen(){
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("welcome to the App");
        System.out.println("Press 1 to  login");
        System.out.println("Press 2 to signup");
        System.out.println("Press 0 to exit");
        int choice = 0;
        try {
            choice = Integer.parseInt(br.readLine());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        switch (choice){
            case 1 -> login();
            case 2 -> signUp();
            case 0 -> System.exit(0);
        }
    }

    private void signUp() {
        System.out.println("Enter Name");
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        System.out.println("Enter Email");
        String email = sc.nextLine();
        String genOTP = GenrateOTP.getOTP();
        SendOTPService.sendOTP(email,genOTP);
        System.out.println("Enter the OTP");
        String otp = sc.nextLine();
        if (otp.equals(genOTP)){
            User user = new User(name , email);
            int response = UserService.saveUser(user);
            switch (response){
                case 0 -> System.out.println("User Register");
                case 1 -> System.out.println("User already exists");

            }
        }else {
            System.out.println();
        }

    }

    private void login() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Email");
        String email = sc.nextLine();
        try {
            if (UserDAO.isExists(email)) {
                String genOTP = GenrateOTP.getOTP();
                SendOTPService.sendOTP(email,genOTP);
                System.out.println("Enter the OTP");
                String otp = sc.nextLine();
                if (otp.equals(genOTP)){
                    new UserView(email).home();
                }else {
                    System.out.println("Wrong OTP");
                }
            }else {
                System.out.println("User NOT Found");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
