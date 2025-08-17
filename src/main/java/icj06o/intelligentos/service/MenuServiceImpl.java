package icj06o.intelligentos.service;

import icj06o.intelligentos.model.Menu;
import icj06o.intelligentos.model.View;
import icj06o.intelligentos.repository.MenuRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MenuServiceImpl implements MenuService {
    private final MenuRepository menuRepository;

    public MenuServiceImpl(MenuRepository menuRepository) {
        this.menuRepository = menuRepository;
    }

    public Optional<Menu> getMenuById(Long id) {
        return menuRepository.findById(id);
    }

    public List<Menu> getMenusByParent(Long id) {
        return menuRepository.findMenusByParentMenu(id);
    }

    public Menu createMenu(Menu menu) {
        return menuRepository.save(menu);
    }

    public Menu updateMenuName(Long id, String name) {
        Optional<Menu> optionalMenu = menuRepository.findById(id);
        if (optionalMenu.isPresent()) {
            Menu menu = optionalMenu.get();
            menu.setName(name);
            return menuRepository.save(menu);
        } else {
            throw new RuntimeException("Menu not found");
        }
    }

    public Menu updateMenuView(Long id, View view) {
        Optional<Menu> optionalMenu = menuRepository.findById(id);
        if (optionalMenu.isPresent()) {
            Menu menu = optionalMenu.get();
            menu.setView(view);
            return menuRepository.save(menu);
        } else {
            throw new RuntimeException("Menu not found");
        }
    }

    public void deleteMenu(Long id) {
        menuRepository.deleteById(id);
    }
}
