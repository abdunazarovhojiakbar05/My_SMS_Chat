package service;

import dto.UserDTO;
import entity.User;
import enums.Status;
import enums.UserRole;
import repository.UserRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserService {
    private static UserService userService;

    private UserService() {
    }

    public static UserService getInstance() {
        if (userService == null) {
            userService = new UserService();
        }
        return userService;
    }


    private final UserRepository userRepository = UserRepository.getInstance();

    public List<UserDTO> getAllUsers() {
        List<User> list = userRepository.getList();

        List<UserDTO> res = new ArrayList<>();

        for (User user : list) {
            UserDTO dto = new UserDTO(user.getId(), user.getFullName(), user.getEmail(), user.getPassword());
            res.add(dto);
        }

        return res;
    }


    public List<UserDTO> searchUser(String fullNameOrEmail) {
        fullNameOrEmail = fullNameOrEmail.toLowerCase();
        List<UserDTO> userList = getAllUsers();
        List<UserDTO> res = new ArrayList<>();
        for (UserDTO dto : userList) {
            if (dto.fullName().toLowerCase().contains(fullNameOrEmail)
                    || dto.email().toLowerCase().contains(fullNameOrEmail)) {
                res.add(dto);
            }
        }
        return res;
    }

    public Optional<User> getUserById(String id) {
        return userRepository.getUserById(id);
    }


    public boolean blockUserByEmail(String email) {
        Optional<User> userOptional = userRepository.getUserByEmail(email);

        if (userOptional.isPresent()) {
            User user1 = userOptional.get();
            if (user1.getStatus().equals(Status.ACTIVE)) {
                user1.setStatus(Status.BLOCK);
                return true;
            }
        }

        return false;
    }

    public boolean activeUserByEmail(String email) {
        Optional<User> userOptional = userRepository.getUserByEmail(email);

        if (userOptional.isPresent()) {
            User user1 = userOptional.get();
            if (user1.getStatus().equals(Status.BLOCK)) {
                user1.setStatus(Status.ACTIVE);
                return true;
            }
        }

        return false;
    }

    public void saveUser(UserDTO userDTO, Status status, UserRole role) {
        User user = new User(userDTO.id(), userDTO.fullName(), userDTO.email(), userDTO.password(), status, role );
       userRepository.saveUser(user);
    }
}