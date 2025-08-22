package tentech.appplaza.model.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
public class GenreRequest {
    private String name;
    private String description;
}
