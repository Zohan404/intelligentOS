package icj06o.intelligentos.repository;

import icj06o.intelligentos.model.MenuApplication;
import icj06o.intelligentos.model.MenuApplicationKey;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MenuApplicationRepository extends JpaRepository<MenuApplication, MenuApplicationKey> {
    @Query("SELECT a FROM MenuApplication a WHERE a.menu.id = :id")
    List<MenuApplication> findMenuApplicationsByParentMenu(Long id);
}
