package tentech.appplaza.model.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Setter
@Getter
@Builder
public class GenreResponse {
    private Long id;
    private String genreName;
    private String description;
    private LocalDate createDate;
}
