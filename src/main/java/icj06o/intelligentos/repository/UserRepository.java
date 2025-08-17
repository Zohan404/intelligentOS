package icj06o.intelligentos.repository;

import icj06o.intelligentos.model.Family;
import icj06o.intelligentos.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {
    List<User> getUsersByFamily(Family family);
}
