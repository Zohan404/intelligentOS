package icj06o.intelligentos.repository;

import icj06o.intelligentos.model.Menu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MenuRepository extends JpaRepository<Menu, Long> {
    @Query("SELECT m FROM Menu m WHERE m.parentMenu.id = :id")
    List<Menu> findMenusByParentMenu(Long id);
}
