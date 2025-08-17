package icj06o.intelligentos.service;

import icj06o.intelligentos.model.Menu;
import icj06o.intelligentos.model.MenuApplication;
import icj06o.intelligentos.model.MenuApplicationKey;
import icj06o.intelligentos.repository.MenuApplicationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MenuApplicationServiceImpl implements MenuApplicationService {
    private final MenuApplicationRepository menuApplicationRepository;

    public MenuApplicationServiceImpl(MenuApplicationRepository menuApplicationRepository) {
        this.menuApplicationRepository = menuApplicationRepository;
    }

    public List<MenuApplication> getMenuApplicationsByParent(Menu menu) {
        return menuApplicationRepository.findMenuApplicationsByParentMenu(menu.getId());
    }

    public void createMenuApplication(MenuApplication menuApplication) {
        menuApplicationRepository.save(menuApplication);
    }

    public void updateMenuApplicationId(MenuApplication menuApplication, Menu menu) {
        MenuApplicationKey oldKey = menuApplication.getId();
        menuApplication.setId(new MenuApplicationKey(menu.getId(), oldKey.getApplicationId()));
        menuApplication.setMenu(menu);
        menuApplicationRepository.deleteById(oldKey);
        menuApplicationRepository.save(menuApplication);
    }

    public void updateMenuApplication(MenuApplicationKey id, String icon) {
        Optional<MenuApplication> optionalMenuApplication = menuApplicationRepository.findById(id);
        if (optionalMenuApplication.isPresent()) {
            MenuApplication menuApplication = optionalMenuApplication.get();
            menuApplication.setIcon(icon);
            menuApplicationRepository.save(menuApplication);
        } else {
            throw new RuntimeException("Menu not found");
        }
    }

    public void runApplication(MenuApplicationKey id) {
        Optional<MenuApplication> optionalMenuApplication = menuApplicationRepository.findById(id);
        if (optionalMenuApplication.isPresent()) {
            MenuApplication menuApplication = optionalMenuApplication.get();
            if (menuApplication.getIsRunning()) {
                throw new UnsupportedOperationException("Operation not supported");
            }
            menuApplication.setIsRunning(true);
            menuApplicationRepository.save(menuApplication);
        } else {
            throw new RuntimeException("Menu not found");
        }
    }

    public void closeApplication(MenuApplicationKey id) {
        Optional<MenuApplication> optionalMenuApplication = menuApplicationRepository.findById(id);
        if (optionalMenuApplication.isPresent()) {
            MenuApplication menuApplication = optionalMenuApplication.get();
            if (!menuApplication.getIsRunning()) {
                throw new UnsupportedOperationException("Operation not supported");
            }
            menuApplication.setIsRunning(false);
            menuApplicationRepository.save(menuApplication);
        } else {
            throw new RuntimeException("Menu not found");
        }
    }

    public void deleteMenuApplication(MenuApplicationKey id) {
        menuApplicationRepository.deleteById(id);
    }
}
