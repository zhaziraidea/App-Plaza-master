package tentech.appplaza.mapper;

import org.springframework.stereotype.Component;
import tentech.appplaza.entity.Genre;
import tentech.appplaza.model.dto.GenreRequest;
import tentech.appplaza.model.dto.GenreResponse;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


@Component
public class GenreMapper {

    public GenreResponse mapToResponse(Genre genre){
        return GenreResponse.builder()
                .id(genre.getId())
                .genreName(genre.getGenreName())
                .description(genre.getDescription())
                .createDate(genre.getCreateDate())
                .build();
    }

    public Genre mapToEntity (GenreRequest genreRequest){
        return Genre.builder()
                .genreName(genreRequest.getName())
                .description(genreRequest.getDescription())
                .createDate(LocalDate.now())
                .build();
    }

    public List<GenreResponse> mapToList(List<Genre> genres) {
        List<GenreResponse> genreResponses = new ArrayList<>();
        for (Genre genre : genres) {
            genreResponses.add(mapToResponse(genre));
        }
        return genreResponses;
    }
}
