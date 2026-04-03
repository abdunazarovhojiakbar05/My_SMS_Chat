package controller;

import dto.LoginDTO;
import dto.UserDTO;
import enums.UserRole;
import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import service.AuthService;

import java.time.LocalTime;
import java.util.Optional;
import java.util.Properties;
import java.util.Random;
import java.util.concurrent.CompletableFuture;

import static utils.Util.getStr;
import static utils.Util.getNum;

public class AuthController {

    private final AuthService authService = AuthService.getInstance();
    private final UserController userController = new UserController();

    public void authMenu() {
        while (true) {
            System.out.println("""
                    1. Login
                    2. Registration
                    0. Exit""");
            int menu = getNum("Choose one");
            switch (menu) {
                case 1 -> login();
                case 2 -> registration();
                case 0 -> {
                    return;
                }
            }
        }
    }

    private void registration() {
        String fullName = getStr("Enter full name");
        String email = getStr("Enter email");
        String password = getStr("Enter password");

        int randomNumber = new Random().nextInt(10000, 100000);
        sendMessage(email, randomNumber);

        LocalTime localTime = LocalTime.now().plusMinutes(1);
        int number = getNum("Enter code");

        if (LocalTime.now().isBefore(localTime) && number == randomNumber) {
            System.out.println("Ok");
            UserDTO dto = new UserDTO("", fullName, email, password);
            boolean res = authService.registration(dto);
            if (res) {
                System.out.println("Success");
            } else {
                System.out.println("Registration error");
            }
        } else {
            System.out.println("Error (Time out or wrong code)");
        }
    }

    public void login() {
        String email = getStr("Enter email");
        String password = getStr("Enter password");
        LoginDTO dto = new LoginDTO(email, password);
        Optional<UserRole> optional = authService.login(dto);
        if (optional.isEmpty()) {
            System.out.println("wrong");
            return;
        }
        UserRole role = optional.get();
        if (role.equals(UserRole.ADMIN)) {
            AdminController.menu();
        } else {
            userController.menu();
        }
    }

    private void sendMessage(String email, int num) {
        Properties properties = new Properties();
        properties.put("mail.smtp.host", "sandbox.smtp.mailtrap.io");
        properties.put("mail.smtp.port", "587");
        properties.put("mail.smtp.starttls.enable", "true");
        properties.put("mail.smtp.auth", "true");

        String userName = "8cac2201da4c11";
        String password = "c33bb72c032b4d";


        Session session = Session.getInstance(properties, new jakarta.mail.Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(userName, password);
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setSubject("Verification Code");
            message.setContent("<h1 style=\"color:red;\">Your code: " + num + "</h1>", "text/html");
            message.setFrom(new InternetAddress("test@example.com"));
            message.setRecipient(Message.RecipientType.TO, new InternetAddress(email));

            CompletableFuture.runAsync(() -> {
                try {
                    Transport.send(message);
                    System.out.println("\n[System] Email sent to: " + email);
                } catch (MessagingException e) {
                    e.printStackTrace();
                }
            });

        } catch (MessagingException e) {
            e.printStackTrace();
        }

        System.out.println("Message sending initiated...");
    }
}