package icj06o.intelligentos.service;

import icj06o.intelligentos.model.Family;
import icj06o.intelligentos.model.Menu;
import icj06o.intelligentos.model.User;
import icj06o.intelligentos.model.View;
import icj06o.intelligentos.repository.MenuRepository;
import icj06o.intelligentos.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final MenuRepository menuRepository;

    public UserServiceImpl(UserRepository userRepository, MenuRepository menuRepository) {
        this.userRepository = userRepository;
        this.menuRepository = menuRepository;
    }

    public List<User> getAllUsersByFamily(Family family) {
        return userRepository.getUsersByFamily(family);
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public User createUser(User user) {
        Menu menu = new Menu(
                user.getUserName() + "'s Main Menu",
                View.DASHES,
                null);
        menuRepository.save(menu);
        user.setMainMenu(menu);
        return userRepository.save(user);
    }

    public void updateUserName(Long id, String username) {
        Optional<User> optionalUser = userRepository.findById(id);
        if (optionalUser.isPresent()) {
            User user = optionalUser.get();
            user.setUserName(username);
            userRepository.save(user);
        } else {
            throw new RuntimeException("User not found");
        }
    }

    public void updateBackground(Long id, String newBackground) {
        Optional<User> optionalUser = userRepository.findById(id);
        if (optionalUser.isPresent()) {
            User user = optionalUser.get();
            user.setBackground(newBackground);
            userRepository.save(user);
        } else {
            throw new RuntimeException("User not found");
        }
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
