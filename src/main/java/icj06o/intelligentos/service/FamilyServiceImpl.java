package icj06o.intelligentos.service;

import icj06o.intelligentos.model.Family;
import icj06o.intelligentos.repository.FamilyRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FamilyServiceImpl implements FamilyService {
    private final FamilyRepository familyRepository;

    public FamilyServiceImpl(FamilyRepository familyRepository) {
        this.familyRepository = familyRepository;
    }

    public List<Family> getAllFamilies() {
        return familyRepository.findAll();
    }

    public Optional<Family> getFamilyById(Long id) {
        return familyRepository.findById(id);
    }

    public Family createFamily(Family family) {
        return familyRepository.save(family);
    }

    public void updateFamily(Long id, Family updatedfamily) {
        Optional<Family> optionalFamily = familyRepository.findById(id);
        if (optionalFamily.isPresent()) {
            Family family = optionalFamily.get();
            family.setName(updatedfamily.getName());
            familyRepository.save(family);
        } else {
            throw new RuntimeException("Family not found");
        }
    }

    public void deleteFamily(Long id) {
        familyRepository.deleteById(id);
    }
}
