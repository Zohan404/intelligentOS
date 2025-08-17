package icj06o.intelligentos.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class MenuApplicationKey implements Serializable {
    @Column(name = "menu_id")
    private Long menuId;

    @Column(name = "application_id")
    private Long applicationId;

    public MenuApplicationKey() {}

    public MenuApplicationKey(Long menuId, Long applicationId) {
        this.menuId = menuId;
        this.applicationId = applicationId;
    }

    public Long getMenuId() {
        return menuId;
    }

    public void setMenuId(Long menuId) {
        this.menuId = menuId;
    }

    public Long getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(Long applicationId) {
        this.applicationId = applicationId;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        MenuApplicationKey menuApplicationKey = (MenuApplicationKey) obj;
        return Objects.equals(menuId, menuApplicationKey.menuId)
                && Objects.equals(applicationId, menuApplicationKey.applicationId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(menuId, applicationId);
    }
}
