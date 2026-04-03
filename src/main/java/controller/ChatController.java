
package controller;

import dto.MessageDTO;
import dto.UserDTO;
import service.ChatService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import static utils.Util.*;

public class ChatController {
    private static ChatController chatController;

    private ChatController() {
    }

    public static ChatController getInstance() {
        if (chatController == null) {
            chatController = new ChatController();
        }
        return chatController;
    }


    private final ChatService chatService = ChatService.getInstance();


    public void showUserChats() {

    }


    public void chat(UserDTO dto) {
        while (true) {

            final var l = System.currentTimeMillis();
            LocalDate locale = LocalDate.now();
            locale = locale.minusDays(1);
            LocalDate lastDate = locale;

            System.out.println("\n" + "=".repeat(20) + " " + dto.fullName() + " " + "=".repeat(20));

            List<MessageDTO> list = chatService.getChat(currentUserId, dto.id());

            for (MessageDTO message : list) {
                LocalDate currentDate = message.date();


                if (!currentDate.isEqual(lastDate)) {
                    String formattedDate = currentDate.format(DateTimeFormatter.ofPattern("d MMMM"));
                    System.out.println("\n" + " ".repeat(25) + "----- " + formattedDate + " -----");
                    lastDate = currentDate;
                }


                String timeStr = message.time().toString().substring(0, 5);


                if (message.fromId().equals(currentUserId)) {
                    System.out.printf("%80s (%s) (You)\n", message.sms(), timeStr);
                } else {
                    System.out.printf("%s (%s) ●\n", message.sms(), timeStr);
                }
            }

            System.out.println("""
                    1. Write
                    2. Delete
                    3. Edit
                    4. Back
                    """);

            int menu = getNum("Choose one");
            switch (menu) {
                case 1 -> write(dto.id());
                case 2 -> delete(dto);
                case 3 -> edit(dto);
                case 4 -> {
                    return;
                }
            }
        }
    }

    private void write(String toUserId) {


        String text = getStr("write");
        MessageDTO dto = new MessageDTO("", currentUserId, toUserId, text, null, null);
        chatService.createMessage(dto);
    }

    private void delete(UserDTO dto) {
        List<MessageDTO> list = chatService.getChat(currentUserId, dto.id());

        for (MessageDTO messageDTO : list){

            if(messageDTO.fromId().equals(currentUserId)){
                System.out.println("-> " + messageDTO.sms());
            }
        }

        String message = getStr("O'chirish uchun xabar matnini kiriting");
        boolean res = chatService.deleteChat(message, currentUserId, dto.id());

        if (res) System.out.println("Xabar o'chirildi!");
        else System.out.println("Xabar topilmadi yoki sizga tegishli emas!");
    }



    private void edit(UserDTO dto) {
        List<MessageDTO> list = chatService.getChat(currentUserId, dto.id());

        for (MessageDTO messageDTO : list){

            if(messageDTO.fromId().equals(currentUserId)){
                System.out.println("-> " + messageDTO.sms());
            }
        }

        String message = getStr("tahrirlash uchun xabar matnini tanlang");
        String newSms = getStr("yangi xabar yozing");
        boolean res = chatService.updateChat(message, currentUserId, dto.id(),newSms );

        if (res) System.out.println("Xabar tahrirlandi!");
        else System.out.println("Xabar topilmadi yoki sizga tegishli emas!");

    }


}
