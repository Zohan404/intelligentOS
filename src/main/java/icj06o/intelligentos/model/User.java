package icj06o.intelligentos.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(name = "username", nullable = false)
    private String userName;

    @ManyToOne
    @JoinColumn(name = "family_id")
    private Family family;

    @Column(name = "role", nullable = false)
    private String role;

    @Column(name = "background")
    private String background;

    @OneToOne
    @JoinColumn(name = "main_menu_id")
    private Menu mainMenu;

    public User() {}

    public User(String userName, Family family, String role, String background, Menu mainMenu) {
        this.userName = userName;
        this.family = family;
        this.role = role;
        this.background = background;
        this.mainMenu = mainMenu;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public Family getFamily() {
        return family;
    }

    public void setFamily(Family family) {
        this.family = family;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getBackground() {
        return background;
    }

    public void setBackground(String background) {
        this.background = background;
    }

    public Menu getMainMenu() {
        return mainMenu;
    }

    public void setMainMenu(Menu mainMenu) {
        this.mainMenu = mainMenu;
    }
}
