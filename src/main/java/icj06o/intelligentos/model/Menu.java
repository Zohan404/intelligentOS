package icj06o.intelligentos.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "menus")
public class Menu {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "view")
    private View view;

    @ManyToOne
    @JoinColumn(name = "parent_menu")
    private Menu parentMenu;

    @OneToMany(mappedBy = "parentMenu")
    private List<Menu> sideMenus = new ArrayList<>();

    @OneToMany(mappedBy = "menu")
    private List<MenuApplication> menuApplications = new ArrayList<>();

    public Menu() { }

    public Menu(String name, View view, Menu parentMenu) {
        this.name = name;
        this.view = view;
        this.parentMenu = parentMenu;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public View getView() {
        return view;
    }

    public void setView(View view) {
        this.view = view;
    }

    public Menu getParentMenu() {
        return parentMenu;
    }

    public void setParentMenu(Menu parentMenu) {
        this.parentMenu = parentMenu;
    }

    public List<Menu> getSideMenus() {
        return sideMenus;
    }

    public void setSideMenus(List<Menu> sideMenus) {
        this.sideMenus = sideMenus;
    }

    public List<MenuApplication> getMenuApplications() {
        return menuApplications;
    }

    public void setMenuApplications(List<MenuApplication> menuApplications) {
        this.menuApplications = menuApplications;
    }
}
