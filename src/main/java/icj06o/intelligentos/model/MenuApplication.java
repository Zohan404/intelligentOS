package icj06o.intelligentos.model;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "menu_applications")
public class MenuApplication {
    @Id
    private MenuApplicationKey id;

    @ManyToOne
    @MapsId("menuId")
    @JoinColumn(name = "menu_id")
    private Menu menu;

    @ManyToOne
    @MapsId("applicationId")
    @JoinColumn(name = "application_id")
    private Application application;

    @Column(name = "icon", nullable = false, length = 255)
    private String icon;

    @Column(name = "is_running", nullable = false)
    private Boolean isRunning;

    @Column(name = "downloaded_at", nullable = false)
    private Date downloadedAt;

    public MenuApplication() {}

    public MenuApplication(Menu menu, Application application) {
        this.id = new MenuApplicationKey(menu.getId(), application.getId());
        this.menu = menu;
        this.application = application;
        this.icon = application.getName();
        this.isRunning = false;
        this.downloadedAt = new Date();
    }

    public MenuApplicationKey getId() {
        return id;
    }

    public void setId(MenuApplicationKey id) {
        this.id = id;
    }

    public Menu getMenu() {
        return menu;
    }

    public void setMenu(Menu menu) {
        this.menu = menu;
    }

    public Application getApplication() {
        return application;
    }

    public void setApplication(Application application) {
        this.application = application;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public Boolean getIsRunning() {
        return isRunning;
    }

    public void setIsRunning(Boolean isRunning) {
        this.isRunning = isRunning;
    }

    public Date getDownloadedAt() {
        return downloadedAt;
    }

    public void setDownloadedAt(Date downloadedAt) {
        this.downloadedAt = downloadedAt;
    }
}
