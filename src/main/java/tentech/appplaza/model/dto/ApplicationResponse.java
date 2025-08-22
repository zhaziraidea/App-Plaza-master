package tentech.appplaza.model.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import tentech.appplaza.entity.Genre;
import tentech.appplaza.enums.Status;

import java.time.LocalDate;

@Setter
@Getter
@Builder
public class ApplicationResponse {
    private Long id;
    private String name;
    private String description;
    private String version;
    private Status appStatus;
//    private String genreName;
    private GenreResponse genreId;
//    private GenreResponse genreResponse;
    private LocalDate localDate;
}
