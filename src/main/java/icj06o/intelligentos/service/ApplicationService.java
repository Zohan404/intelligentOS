package icj06o.intelligentos.service;

import icj06o.intelligentos.model.Application;

import java.util.List;

public interface ApplicationService {
    List<Application> getAllApplications();
    Application createApplication(Application application);
}
