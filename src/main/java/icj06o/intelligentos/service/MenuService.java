package icj06o.intelligentos.service;

import icj06o.intelligentos.model.Menu;
import icj06o.intelligentos.model.View;

import java.util.List;
import java.util.Optional;

public interface MenuService {
    Optional<Menu> getMenuById(Long id);
    List<Menu> getMenusByParent(Long id);
    Menu createMenu(Menu menu);
    Menu updateMenuName(Long id, String name);
    Menu updateMenuView(Long id, View view);
    void deleteMenu(Long id);
}
