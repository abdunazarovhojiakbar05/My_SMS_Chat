package controller;

import dto.UserDTO;
import service.UserService;

import java.util.List;

import static utils.Util.*;

public class UserController {



    private final ChatController chatController = ChatController.getInstance();
    private final UserService userService = UserService.getInstance();


    public void menu() {
        while ( true ) {
            System.out.println("""
                    1. My chats
                    2. Users
                    3. Search
                    0 Log out""");
            int menu = getNum("Choose one");
            switch (menu) {
                case 1 -> { chatController.showUserChats(); }
                case 2 -> { showAllUsers(); }
                case 3 -> { searchUser(); }
                case 0 ->{return;}
            }
        }
    }

    private void showAllUsers() {
        ///  hamma userlar chiqadi
        List<UserDTO> list = userService.getAllUsers();
        for (int i = 0; i < list.size(); i++) {
            System.out.println( i + ":  " + list.get(i).fullName() );
        }
        /// indexini tanlab chat class ga otadi
        int index = getNum("Choose one by index");
        UserDTO dto = list.get(index);
        chatController.chat(dto);
    }

    private void searchUser() {
        /// userni ismi yoki emaili kiritiladi
        String fullNameOrEmail = getStr("Enter full name or email");
        List<UserDTO> userList = userService.searchUser(fullNameOrEmail);  /// ism yoki gmail orqali serch boladi

        ///  topilgan nomzodlar chiadi
        for (int i = 0; i < userList.size(); i++) {
            System.out.println( i + ":  " + userList.get(i).fullName() + "  " + userList.get(i).email() );
        }

        /// indexini tanlab chat class ga otadi
        int index = getNum("Choose one by index");
        UserDTO dto = userList.get(index);
        chatController.chat(dto);
    }


}