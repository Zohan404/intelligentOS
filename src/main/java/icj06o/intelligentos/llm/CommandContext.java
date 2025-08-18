package icj06o.intelligentos.llm;

import java.util.List;

public class CommandContext {
    private String currentMenu;
    private String userRole;
    private List<String> availableCommands;
    private List<String> availableApps;
    private List<String> availableMenus;

    public CommandContext(String currentMenu,
                          String userRole,
                          List<String> availableCommands,
                          List<String> availableApps,
                          List<String> availableMenus) {
        this.currentMenu = currentMenu;
        this.userRole = userRole;
        this.availableCommands = availableCommands;
        this.availableApps = availableApps;
        this.availableMenus = availableMenus;
    }

    public String getCurrentMenu() {
        return currentMenu;
    }

    public void setCurrentMenu(String currentMenu) {
        this.currentMenu = currentMenu;
    }

    public String getUserRole() {
        return userRole;
    }

    public void setUserRole(String userRole) {
        this.userRole = userRole;
    }

    public List<String> getAvailableCommands() {
        return availableCommands;
    }

    public void setAvailableCommands(List<String> availableCommands) {
        this.availableCommands = availableCommands;
    }

    public List<String> getAvailableApps() {
        return availableApps;
    }

    public void setAvailableApps(List<String> availableApps) {
        this.availableApps = availableApps;
    }

    public List<String> getAvailableMenus() {
        return availableMenus;
    }

    public void setAvailableMenus(List<String> availableMenus) {
        this.availableMenus = availableMenus;
    }
}
