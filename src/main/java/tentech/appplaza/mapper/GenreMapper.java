package tentech.appplaza.mapper;


import org.springframework.stereotype.Component;
import tentech.appplaza.entity.Genre;
import tentech.appplaza.model.dto.GenreRequest;
import tentech.appplaza.model.dto.GenreResponse;

import java.time.LocalDate;


@Component
public class GenreMapper {

//    public GenreResponse mapToResponse(Genre genre) {
//        if(genre.getName() != null){
//            throw new RuntimeException("genre is nulll");
//        }
//        else {
//            return GenreResponse.builder()
//                    .id(genre.getId())
//                    .name(genre.getName())
//                    .description(genre.getDescription())
//                    .createDate(LocalDate.now())
//                    .build();
//        }
//    }

    public GenreResponse mapToResponse(Genre genre){
        return GenreResponse.builder()
                .id(genre.getId())
                .name(genre.getName())
                .description(genre.getDescription())
                .createDate(genre.getCreateDate())
                .build();
    }

    public Genre mapToEntity (GenreRequest genreRequest){
        return Genre.builder()
                .name(genreRequest.getName())
                .description(genreRequest.getDescription())
                .createDate(LocalDate.now())
                .build();
    }

//    public Genre mapToEntity(GenreRequest genreRequest) {
//        Genre genre = new Genre();
//        genre.setName(genreRequest.getName());
//        genre.setDescription(genreRequest.getDescription());
//        return genre;
//    }
}
