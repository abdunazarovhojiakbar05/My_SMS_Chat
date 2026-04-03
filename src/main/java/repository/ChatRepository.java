
package repository;

import entity.Message;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ChatRepository {
    private static ChatRepository chatRepository;

    private ChatRepository() {
    }

    public static ChatRepository getInstance() {
        if (chatRepository == null) {
            chatRepository = new ChatRepository();
        }
        return chatRepository;
    }


    public void saveMessage(Message message) {
        List<Message> list = getList();
        list.add(message);
        saveList(list);
    }


    public List<Message> getAllMessages() {
        return getList();
    }


    private void saveList(List<Message> list) {

        try {
            FileOutputStream fileOutputStream = new FileOutputStream("src/main/java/repository/chat.txt");
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
            objectOutputStream.writeObject(list);
            objectOutputStream.close();
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public List<Message> getList() {
        try {
            FileInputStream fileInputStream = new FileInputStream("src/main/java/repository/chat.txt");
            ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
            List<Message> list = (List<Message>) objectInputStream.readObject();
            objectInputStream.close();
            return list;
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }
        return Collections.emptyList();
    }


    {
        List<Message> currentList = getList();
        if (currentList.isEmpty()) {
            List<Message> list = new ArrayList<>();
            list.add(new Message("wert", "qwer", "wqer"));
            saveList(list);
        }
    }

    public boolean deleteMessageById(String messageId) {
        List<Message> list = new ArrayList<>(getList());


        boolean removed = list.removeIf(xat -> xat.getId().equals(messageId));

        if (removed) {
            saveList(list);
            return true;
        }
        return false;
    }


    public boolean updateMessageById(String id, String newSms) {

        List<Message> list = new ArrayList<>(getList());

        boolean updated = false;

        for (Message xat : list) {
            if (xat.getId().equals(id)) {
                xat.setSms(newSms);
                updated = true;
            }
        }

        if (updated) {
            saveList(list);
            return true;
        }

        return false;
    }
}
