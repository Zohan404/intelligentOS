package icj06o.intelligentos.service;

import icj06o.intelligentos.model.Family;
import icj06o.intelligentos.model.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    List<User> getAllUsersByFamily(Family family);
    Optional<User> getUserById(Long id);
    User createUser(User user);
    void updateUserName(Long id, String userName);
    void updateBackground(Long id, String newBackground);
    void deleteUser(Long id);
}
