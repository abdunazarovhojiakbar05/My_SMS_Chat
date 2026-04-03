package controller;

import dto.UserDTO;

import enums.Status;
import enums.UserRole;
import service.UserService;

import java.util.List;

import java.util.UUID;

import static utils.Util.getNum;
import static utils.Util.getStr;

public class AdminController {

    private static UserService userService;

    public static void menu() {
        while (true) {
            System.out.println("""
                          ==== ADMIN PANEL ====
                     1. Barcha foydalanuvchilar ro'yxati
                     2. Foydalanuvchini bloklash (ID bo'yicha)
                     3. Blokdan chiqarish
                     4. Umumiy xabarlar soni (Statistika)
                     5. Foydalanuvchini qoshish
                     6. Foydalanuvchini olib tashlash
                     7. Tizimdan chiqish
                    """);
            int menu = getNum("tanlang");

            switch (menu) {
                case 1 -> showAllUsers();
                case 2 -> blockUser();
                case 3 -> activeUser();
                case 4 -> statistics();
                case 5 -> addUser();
                case 6 -> deleteUser();
                case 7 -> {
                    return;
                }
            }
        }
    }

    public static void showAllUsers() {

        List<UserDTO> list = userService.getAllUsers();

        for (UserDTO user : list) {
            System.out.printf("Ism Familia: %-15s | email: %-15s \n", user.fullName(), user.email());
        }
    }

    public static void blockUser() {
        showAllUsers();
        String email = getStr("email ni kiriting");

        boolean res = userService.blockUserByEmail(email);
        if (res) System.out.println("foydalanuchi bloklandi");
        else System.out.println("fodlanuvchi bloklanmadi");
    }

    public static void activeUser() {
        showAllUsers();
        String email = getStr("email ni kiriting");

        boolean res = userService.activeUserByEmail(email);
        if (res) System.out.println("foydalanuchi bloklandi");
        else System.out.println("fodlanuvchi bloklanmadi");
    }

    public static void statistics() {
    }

    public static void addUser() {

        String fullName = getStr("To'liq isingizni kiriting");
        String email = getStr("email kiriting");
        String password = getStr("Parolni kiriting");
        String id = UUID.randomUUID().toString();
        Status status = Status.ACTIVE;
        UserRole role =  UserRole.USER;

        userService.saveUser(new UserDTO(id, fullName, email, password), status, role);
          System.out.println("foydalanuchi saqlandi✅");



    }

    public static void deleteUser() {




    }


}
