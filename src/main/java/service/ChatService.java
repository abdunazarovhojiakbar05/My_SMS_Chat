    package service;

    import dto.MessageDTO;
    import entity.Message;
    import entity.User;
    import enums.Status;
    import repository.ChatRepository;

    import java.util.ArrayList;
    import java.util.List;

    public class ChatService {
        private static ChatService chatService;

        private ChatService() {
        }

        public static ChatService getInstance() {
            if (chatService == null) {
                chatService = new ChatService();
            }
            return chatService;
        }


        private final ChatRepository chatRepository = ChatRepository.getInstance();
        private final UserService userService = UserService.getInstance();


        public List<MessageDTO> getChat(String currentUserId, String toId) {
            List<Message> list = chatRepository.getList();
            List<MessageDTO> res = new ArrayList<>();
            for (Message message : list) {
                if ((message.getFromUserId().equals(currentUserId) && message.getToUserId().equals(toId))
                        || (message.getFromUserId().equals(toId) && message.getToUserId().equals(currentUserId))) {
                    res.add(new MessageDTO(message.getId(), message.getFromUserId(), message.getToUserId(), message.getSms(), message.getLocalDate(), message.getLocalTime()));
                }
            }
            return res;
        }


        public void createMessage(MessageDTO dto) {
            User user = userService.getUserById(dto.fromId()).get();
            if (user.getStatus().equals(Status.BLOCK)) return;
            Message message = new Message(dto.fromId(), dto.toId(), dto.sms());
            chatRepository.saveMessage(message);
        }


        public boolean deleteChat(String messageText, String currentUserId, String toId) {
            List<Message> list = chatRepository.getList();

            for (Message xat : list) {

                if (xat.getFromUserId().equals(currentUserId) &&
                        xat.getToUserId().equals(toId) &&
                        xat.getSms().trim().equalsIgnoreCase(messageText.trim())) {


                    return chatRepository.deleteMessageById(xat.getId());
                }
            }
            return false;
        }

        public boolean updateChat(String message, String currentUserId, String toId, String newSms) {
            List<Message> list = chatRepository.getList();

            for (Message xat : list) {
                if (xat.getFromUserId().equals(currentUserId) &&
                        xat.getToUserId().equals(toId) &&
                        xat.getSms().trim().equalsIgnoreCase(message.trim())) {


                    return chatRepository.updateMessageById(xat.getId(), newSms);
                }
            }
            return false;
        }
    }