package icj06o.intelligentos;

import icj06o.intelligentos.model.*;
import icj06o.intelligentos.service.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1)
public class DataLoader implements CommandLineRunner {
    private final FamilyService familyService;
    private final UserService userService;
    private final ApplicationService applicationService;
    private final MenuService menuService;
    private final MenuApplicationService menuApplicationService;

    public DataLoader(FamilyService familyService,
                      UserService userService,
                      ApplicationService applicationService, MenuService menuService, MenuApplicationService menuApplicationService) {
        this.familyService = familyService;
        this.userService = userService;
        this.applicationService = applicationService;
        this.menuService = menuService;
        this.menuApplicationService = menuApplicationService;
    }

    @Override
    public void run(String... args) {
        System.out.println("kezd");
        Application app1 = applicationService.createApplication(new Application("Receptek app"));
        Application app2 = applicationService.createApplication(new Application("GPS"));
        Application app3 = applicationService.createApplication(new Application("Játékok app"));

        Family family = familyService.createFamily(new Family("Kovács"));
        User user1 = userService.createUser(new User("Arnold", family, "ADMIN", "default", null));

        Menu mainMenu = user1.getMainMenu();
        Menu menu1 = menuService.createMenu(new Menu("Elso mappa", View.DASHES, mainMenu));
        Menu menu2 = menuService.createMenu(new Menu("Masodik mappa", View.DASHES, mainMenu));

        menuApplicationService.createMenuApplication(new MenuApplication(menu1, app1));
        menuApplicationService.createMenuApplication(new MenuApplication(mainMenu, app2));
        System.out.println("vege");
    }
}
