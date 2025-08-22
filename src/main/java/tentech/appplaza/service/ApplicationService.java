package tentech.appplaza.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tentech.appplaza.entity.Application;
import tentech.appplaza.entity.Genre;
import tentech.appplaza.entity.User;
import tentech.appplaza.mapper.ApplicationMapper;
import tentech.appplaza.model.dto.ApplicationRequest;
import tentech.appplaza.model.dto.ApplicationResponse;
import tentech.appplaza.repository.ApplicationRepository;
import tentech.appplaza.repository.UserRepository;

import java.util.ArrayList;
import java.util.List;


@Service
@RequiredArgsConstructor
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final ApplicationMapper applicationMapper;
//    private final GenreMapper genreMapper;
    private final UserService userService;
    private final UserRepository userRepository;

    public ApplicationResponse saveApp(ApplicationRequest applicationRequest) {
        Application application = applicationMapper.mapToEntity(applicationRequest);
        application.setGenreName(applicationRequest.getName());

        applicationRepository.save(application);
        return applicationMapper.mapToResponse(application);
    }

    public ApplicationResponse findById(Long id) {
        Application application = applicationRepository.findById(id).get();
        return applicationMapper.mapToResponse(application);
    }
//
//    public List<ApplicationResponse> findAll(){
//
////            List<Application> applications = applicationRepository.findAll();
////           return mapToList(applications);
//        return applicationRepository.findAll()
//                .stream()
//                .map(mapToList()
//    }
    public void deleteById(Long id) {
        applicationRepository.deleteById(id);
    }

    public ApplicationResponse updateById(Long id, ApplicationRequest applicationRequest) {
//        Application oldApp = a
        Application application = new Application();
        application.setName(applicationRequest.getName());
        application.setDescription(applicationRequest.getDescription());
        application.setVersion(applicationRequest.getVersion());
        applicationRepository.save(application);
        return applicationMapper.mapToResponse(application);
    }


    public List<ApplicationResponse> mapToList(List<Application> applications) {
        List<ApplicationResponse> applicationResponses = new ArrayList<>();
        for (Application application : applications) {
            applicationResponses.add(applicationMapper.mapToResponse(application));
        }
        return applicationResponses;
    }

    public List<ApplicationResponse> downloadApp(Long applicationId, String username) {
        User user = userRepository.findByEmail(username);
        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Not found application with id: " + applicationId));

        List<Application> myApplications = user.getApplications();

        if (!myApplications.contains(application)) {
            myApplications.add(application);
        }
        userRepository.save(user);
        List<Application> applications = applicationRepository.getApplicationsByUserId(user.getId());
        return applications
                .stream()
                .map(applicationMapper :: mapToResponse).toList();
    }

}
