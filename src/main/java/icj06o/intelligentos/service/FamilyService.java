package icj06o.intelligentos.service;

import icj06o.intelligentos.model.Family;

import java.util.List;
import java.util.Optional;

public interface FamilyService {
    List<Family> getAllFamilies();
    Optional<Family> getFamilyById(Long id);
    Family createFamily(Family family);
    void updateFamily(Long id, Family family);
    void deleteFamily(Long id);
}
