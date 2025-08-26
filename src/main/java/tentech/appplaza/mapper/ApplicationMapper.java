package tentech.appplaza.mapper;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import tentech.appplaza.entity.Application;
import tentech.appplaza.model.dto.ApplicationRequest;
import tentech.appplaza.model.dto.ApplicationResponse;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class ApplicationMapper {

    private final GenreMapper genreMapper;

    public ApplicationResponse mapToResponse(Application application) {
        return ApplicationResponse.builder()
                .id(application.getId())
                .name(application.getName())
                .version(application.getVersion())
                .description(application.getDescription())
                .genreName(application.getGenreName())
                .genre(genreMapper.mapToResponse(application.getGenre()))
                .appStatus(application.getAppStatus())
                .localDate(application.getLocalDate())
                .build();
    }

    public List<ApplicationResponse> mapToList(List<Application> applications) {
        List<ApplicationResponse> applicationResponses = new ArrayList<>();
        for (Application application : applications) {
            applicationResponses.add(mapToResponse(application));
        }
        return applicationResponses;
    }

    public Application mapToEntity(ApplicationRequest applicationRequest) {
        return Application.builder()
                .name(applicationRequest.getName())
                .description(applicationRequest.getDescription())
                .appStatus(applicationRequest.getAppStatus())
                .version(applicationRequest.getVersion())
                .localDate(LocalDate.now())
                .build();
    }
}
