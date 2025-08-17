package icj06o.intelligentos.service;

import icj06o.intelligentos.model.Menu;
import icj06o.intelligentos.model.MenuApplication;
import icj06o.intelligentos.model.MenuApplicationKey;

import java.util.List;

public interface MenuApplicationService {
    List<MenuApplication> getMenuApplicationsByParent(Menu menu);
    void createMenuApplication(MenuApplication menuApplication);
    void updateMenuApplicationId(MenuApplication menuApplication, Menu menu);
    void updateMenuApplication(MenuApplicationKey id, String icon);
    void runApplication(MenuApplicationKey id);
    void closeApplication(MenuApplicationKey id);
    void deleteMenuApplication(MenuApplicationKey id);
}
