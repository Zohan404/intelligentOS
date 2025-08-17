package icj06o.intelligentos;

import icj06o.intelligentos.model.*;
import icj06o.intelligentos.service.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.core.annotation.Order;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

@SpringBootApplication
@Order(2)
public class IntelligentOsApplication implements CommandLineRunner {

    private final FamilyService familyService;
    private final UserService userService;
    private final MenuService menuService;
    private final MenuApplicationService menuApplicationService;
    private final ApplicationService applicationService;

    private Family family;
    private User user;
    private Menu menu;

    private final Scanner scanner;

    public IntelligentOsApplication(FamilyService familyService,
                                    UserService userService,
                                    MenuService menuService,
                                    MenuApplicationService menuApplicationService,
                                    ApplicationService applicationService) {
        this.scanner = new Scanner(System.in);
        this.familyService = familyService;
        this.userService = userService;
        this.menuService = menuService;
        this.menuApplicationService = menuApplicationService;
        this.applicationService = applicationService;
    }

    public static void main(String[] args) {
        SpringApplication.run(IntelligentOsApplication.class, args);
    }

    @Override
    public void run(String... args) {
        String command;
        System.out.print("Az alkalmazás elindult. ");

        this.family = familyLogin();
        this.user = userLogin(family);
        this.menu = user.getMainMenu();

        while (true) {
            drawCommands();
            drawMenuSystem();
            command = scanner.nextLine();

            if ("exit".equalsIgnoreCase(command)) {
                System.out.println("Kilépés...");
                shutDownAllApplications(menu);
                break;
            }

            if ("delete-user".equalsIgnoreCase(command) &&
                    !user.getRole().equalsIgnoreCase("ADMIN")) {
                System.out.println("Felhasználó törlése...");

                deleteAllMenusAndApplications(user.getMainMenu());
                userService.deleteUser(user.getId());

                System.out.println("Felhasználó törölve");
                System.out.println("Kilépés...");
                break;
            }

            if ("delete-family".equalsIgnoreCase(command) &&
                    user.getRole().equalsIgnoreCase("ADMIN")) {
                System.out.println("Család törlése...");

                for (User user : userService.getAllUsersByFamily(family)) {
                    deleteAllMenusAndApplications(user.getMainMenu());
                    userService.deleteUser(user.getId());
                }
                familyService.deleteFamily(family.getId());

                System.out.println("Család törölve");
                System.out.println("Kilépés...");
                break;
            }

            handleCommand(command);
        }

        scanner.close();
    }

    private Family familyLogin() {
        System.out.println("Lépjen be!");
        List<Family> families = familyService.getAllFamilies();
        Optional<Family> optionalFamily;
        String command;

        do {
            System.out.println("Melyik családot szeretné választani?");
            for (int i = 0; i < families.size(); i++) {
                System.out.println("-> " + (i + 1) + " - " + families.get(i).getName() + " család");
            }
            System.out.print("> ");
            command = scanner.nextLine();
            optionalFamily = familyService.getFamilyById(Long.parseLong(command));
        } while (optionalFamily.isEmpty());

        return optionalFamily.get();
    }

    private User userLogin(Family family) {
        List<User> users = userService.getAllUsersByFamily(family);
        System.out.println("Üdvözlöm, " + family.getName() + " család!");
        String command;

        do {
            System.out.println("Melyik fiókot szeretné használni?");
            for (int i = 0; i < users.size(); i++) {
                System.out.println("->  " + (i + 1) + " - " + users.get(i).getUserName());
            }
            System.out.print("> ");
            command = scanner.nextLine();
        } while (users.size() < Integer.parseInt(command) - 1);

        return users.get(Integer.parseInt(command) - 1);
    }

    private void handleCommand(String command) {
        String[] commandParts = command.split("-");
        switch (commandParts[0].toLowerCase() + "-" + commandParts[1].toLowerCase()) {
            case "change-familyname":
                changeFamilyName(commandParts);
                break;
            case "add-user":
                addUser(commandParts);
                break;
            case "change-profilename":
                changeProfileName(commandParts);
                break;
            case "change-background":
                changeBackground(commandParts);
                break;
            case "change-view":
                changeView(commandParts);
                break;
            case "change-foldername":
                changeFolderName(commandParts);
                break;
            case "select-folder":
                selectFolder(commandParts);
                break;
            case "delete-folder":
                deleteFolder(commandParts);
                break;
            case "change-icon":
                changeIcon(commandParts);
                break;
            case "run-app":
                runApp(commandParts);
                break;
            case "close-app":
                closeApp(commandParts);
                break;
            case "delete-app":
                deleteApp(commandParts);
                break;
            case "move-app":
                moveApp(commandParts);
                break;
            case "app-store":
                downloadApp();
                break;
            default:
                System.out.println("Ismeretlen parancs: " + command);
        }
    }

    private void changeFamilyName(String[] commandParts) {
        if (!user.getRole().equalsIgnoreCase("ADMIN")) {
            System.out.println("Ismeretlen parancs: " + String.join("-", commandParts));
            return;
        }

        System.out.println("Család nevének módosítása...");
        if (commandParts.length < 3) {
            System.out.println("Családnév megváltoztatásánál hibába ütköztünk.");
        } else {
            familyService.updateFamily(family.getId(), new Family(commandParts[2]));
            System.out.println("Család neve megváltoztatva!");
        }
    }

    private void addUser(String[] commandParts) {
        if (!user.getRole().equalsIgnoreCase("ADMIN")) {
            System.out.println("Ismeretlen parancs: " + String.join("-", commandParts));
            return;
        }

        System.out.println("Felhasználók hozzáadása...");
        try {
            userService.createUser(new User(commandParts[2], family,
                    "USER", "default", null));
            System.out.println("Felhasználók hozzáadva!");
        } catch (Exception ex) {
            System.out.println("Felhasználó hozzáadásánál hibába ütköztünk.");
        }
    }

    private void changeProfileName(String[] commandParts) {
        System.out.println("Profilnév megváltoztatása...");
        if (commandParts.length < 3) {
            System.out.println("Profilnév megváltoztatásánál hibába ütköztünk.");
        } else {
            userService.updateUserName(user.getId(), commandParts[2]);
            System.out.println("Profilnév megváltoztatva!");
        }
    }

    private void changeBackground(String[] commandParts) {
        System.out.println("Háttérkép megváltoztatása...");
        if (commandParts.length < 3) {
            System.out.println("Háttérkép megváltoztatásánál hibába ütköztünk.");
        } else {
            userService.updateBackground(user.getId(), commandParts[3]);
            System.out.println("Háttérkép megváltoztatva!");
        }
    }

    private void changeView(String[] commandParts) {
        System.out.println("Mappa nézetének módosítása...");

        try {
            View view = switch (commandParts[2].toUpperCase()) {
                case "ARROWS" -> View.ARROWS;
                case "DASHES" -> View.DASHES;
                case "STARS" -> View.STARS;
                default -> null;
            };

            menu = menuService.updateMenuView(menu.getId(), view);
            System.out.println("Mappa nézete megváltoztatva!");
        } catch (Exception ex) {
            System.out.println("Mappa nézetének megváltoztatásánál hibába ütköztünk.");
        }
    }

    private void changeFolderName(String[] commandParts) {
        System.out.println("Mappa nevének módosítása...");
        if (commandParts.length < 3) {
            System.out.println("Mappa nevének megváltoztatásánál hibába ütköztünk.");
        } else {
            menu = menuService.updateMenuName(menu.getId(), commandParts[2]);
            System.out.println("Mappa neve megváltoztatva!");
        }
    }

    private void selectFolder(String[] commandParts) {
        System.out.println("Mappa megnyitása...");
        List<Menu> sideMenus = menuService.getMenusByParent(menu.getId());
        sideMenus.addFirst(menu.getParentMenu());

        try {
            Menu selectedMenu = sideMenus.get(Integer.parseInt(commandParts[2]));
            if (selectedMenu != null) {
                menu = selectedMenu;
                System.out.println("Mappa megnyitva!");
            } else {
                System.out.println("Mappa megnyitásánál hibába ütköztünk!");
            }
        } catch (Exception ex) {
            System.out.println("Mappa megnyitásánál hibába ütköztünk!");
        }
    }

    private void deleteFolder(String[] commandParts) {
        System.out.println("Mappa törlése...");
        List<Menu> sideMenus = menuService.getMenusByParent(menu.getId());

        try {
            Menu selectedMenu = sideMenus.get(Integer.parseInt(commandParts[2]) - 1);
            if (selectedMenu != null) {
                deleteAllMenusAndApplications(selectedMenu);
                System.out.println("Mappa törölve!");
            } else {
                System.out.println("Mappa törlésénél hibába ütköztünk!");
            }
        } catch (Exception ex) {
            System.out.println("Mappa törlésénél hibába ütköztünk!");
        }
    }

    private void changeIcon(String[] commandParts) {
        System.out.println("Alkalmazás ikonjának módosítása...");

        List<MenuApplication> applications = menuApplicationService.getMenuApplicationsByParent(menu);
        try {
            MenuApplication application = applications.get(Integer.parseInt(commandParts[2]) - 1);
            menuApplicationService.updateMenuApplication(application.getId(), commandParts[3]);
            System.out.println("Alkalmazás ikonja megváltoztatva!");
        } catch (Exception ex) {
            System.out.println("Alkalmazás ikonjának megváltoztatásánál hibába ütköztünk.");
        }
    }

    private void runApp(String[] commandParts) {
        System.out.println("Alkalmazás futtatása...");

        List<MenuApplication> applications = menuApplicationService.getMenuApplicationsByParent(menu);
        try {
            MenuApplication application = applications.get(Integer.parseInt(commandParts[2]) - 1);
            menuApplicationService.runApplication(application.getId());
            System.out.println("Alkalmazás fut!");
        } catch (Exception ex) {
            System.out.println("Alkalmazás futtatásánál hibába ütköztünk.");
        }
    }

    private void closeApp(String[] commandParts) {
        System.out.println("Alkalmazás bezárása...");

        List<MenuApplication> applications = menuApplicationService.getMenuApplicationsByParent(menu);
        try {
            MenuApplication application = applications.get(Integer.parseInt(commandParts[2]) - 1);
            menuApplicationService.closeApplication(application.getId());
            System.out.println("Alkalmazás bezárva!");
        } catch (Exception ex) {
            System.out.println("Alkalmazás bezárásánál hibába ütköztünk.");
        }
    }

    private void deleteApp(String[] commandParts) {
        System.out.println("Alkalmazás törlése...");

        List<MenuApplication> applications = menuApplicationService.getMenuApplicationsByParent(menu);
        try {
            MenuApplication application = applications.get(Integer.parseInt(commandParts[2]) - 1);
            menuApplicationService.deleteMenuApplication(application.getId());
            System.out.println("Alkalmazás törölve!");
        } catch (Exception ex) {
            System.out.println("Alkalmazás törlésénél hibába ütköztünk.");
        }
    }

    private void moveApp(String[] commandParts) {
        System.out.println("Alkalmazás helyének módosítása...");

        List<MenuApplication> applications = menuApplicationService.getMenuApplicationsByParent(menu);
        List<Menu> menus = menuService.getMenusByParent(menu.getId());
        try {
            MenuApplication application = applications.get(Integer.parseInt(commandParts[2]) - 1);
            Menu toMenu = menus.get(Integer.parseInt(commandParts[3]) - 1);
            menuApplicationService.updateMenuApplicationId(application, toMenu);

            System.out.println("Alkalmazás helye módosítva!");
        } catch (Exception ex) {
            System.out.println("Alkalmazás helyének módosítása közben hibába ütköztünk.");
        }
    }

    private void downloadApp() {
        System.out.println("------------------------------\nÖsszes alkalmazás");
        List<Application> applications = applicationService.getAllApplications();
        for (int i = 0; i < applications.size(); i++) {
            System.out.println((i + 1) + ". - " + applications.get(i).getName());
        }
        System.out.print("------------------------------\nMelyiket kívánja letölteni?\n> ");

        try {
            String command = scanner.nextLine();
            MenuApplication app = new MenuApplication(menu, applications.get(Integer.parseInt(command) - 1));
            menuApplicationService.createMenuApplication(app);
            System.out.println(app.getIcon() + " alkalmazás letöltve!");
        } catch (Exception ex) {
            System.out.println("Alkalmazás letöltése meghiúsult.");
        }
    }

    private void drawCommands() {
        if (user.getRole().equalsIgnoreCase("ADMIN")) {
            System.out.println("-> [change-familyname-(name)]\t\tCsalád nevének módosítása");
            System.out.println("-> [delete-family]\t\t\t\t\tCsalád törlése");
            System.out.println("-> [add-user-(name)]\t\t\t\tCsaládtagok felvétele");
        }
        System.out.println("-> [change-profilename-(name)]\t\tProfilnév módosítása");
        if (!user.getRole().equalsIgnoreCase("ADMIN")) {
            System.out.println("-> [delete-profile]\t\t\t\t\tProfil törlése");
        }
        System.out.println("-> [change-background-(name)]\t\tHáttérkép megváltoztatása");
        System.out.println("-> [change-view-(type)]\t\t\t\tNézet megváltoztatása");
        System.out.println("-> [change-foldername-(name)]\t\tMappa nevének módosítása");
        System.out.println("-> [select-folder-(id)]\t\t\t\tMappa megnyitása");
        System.out.println("-> [delete-folder-(id)]\t\t\t\tMappa törlése az alkalmazásokkal");
        System.out.println("-> [change-icon-(id)-(name)]\t\tAlkalmazás ikonjának módosítása");
        System.out.println("-> [run-app-(id)]\t\t\t\t\tAlkalmazás futtatása");
        System.out.println("-> [close-app-(id)]\t\t\t\t\tAlkalmazás bezárása");
        System.out.println("-> [move-app-(appid)-(folderid)]\tAlkalmazás mozgatása");
        System.out.println("-> [delete-app-(id)]\t\t\t\tAlkalmazás törlése");
        System.out.println("-> [app-store]\t\t\t\t\t\tAlkalmazások letöltése");
        System.out.println("-> [exit]\t\t\t\t\t\t\tKilépés");
    }

    private void drawMenuSystem() {
        List<Menu> sideMenus = menuService.getMenusByParent(menu.getId());
        List<MenuApplication> applications = menuApplicationService.getMenuApplicationsByParent(menu);
        String view = switch (menu.getView()) {
            case View.ARROWS -> "->";
            case View.STARS -> "*";
            case View.DASHES -> "-";
        };

        System.out.println("------------------------------");
        System.out.println("- " + menu.getName() + " -");
        if (menu.getParentMenu() != null) {
            System.out.println("0. " + view + " [] ...");
        }
        for (int i = 0; i < sideMenus.size(); i++) {
            System.out.println((i + 1) + ". " + view + " [] " + sideMenus.get(i).getName() + "...");
        }
        for (int i = 0; i < applications.size(); i++) {
            System.out.println((i + 1) + ". " + view + " " + applications.get(i).getIcon() +
                    (applications.get(i).getIsRunning() ? " (running)" : ""));
        }
        System.out.print("------------------------------\n> ");
    }

    private void shutDownAllApplications(Menu menu) {
        for (MenuApplication app : menuApplicationService.getMenuApplicationsByParent(menu)) {
            if (app.getIsRunning()) {
                menuApplicationService.closeApplication(app.getId());
            }
        }

        for (Menu nextMenu : menuService.getMenusByParent(menu.getId())) {
            shutDownAllApplications(nextMenu);
        }
    }

    private void deleteAllMenusAndApplications(Menu menu) {
        for (MenuApplication app : menuApplicationService.getMenuApplicationsByParent(menu)) {
            menuApplicationService.deleteMenuApplication(app.getId());
        }

        for (Menu nextMenu : menuService.getMenusByParent(menu.getId())) {
            deleteAllMenusAndApplications(nextMenu);
        }

        menuService.deleteMenu(menu.getId());
    }
}
