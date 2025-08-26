package tentech.appplaza.model.dto;

import lombok.Getter;
import lombok.Setter;
import tentech.appplaza.enums.Status;

@Getter
@Setter
public class ApplicationRequest {
    private String name;
    private String description;
    private String version;
    private Status appStatus;
    private String genreName;
    private Long genreId;
}

