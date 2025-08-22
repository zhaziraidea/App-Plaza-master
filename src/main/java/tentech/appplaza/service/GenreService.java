package tentech.appplaza.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tentech.appplaza.entity.Genre;
import tentech.appplaza.mapper.GenreMapper;
import tentech.appplaza.model.dto.GenreRequest;
import tentech.appplaza.model.dto.GenreResponse;
import tentech.appplaza.repository.GenreRepository;

@Service
@RequiredArgsConstructor
@Slf4j
public class GenreService {
    private final GenreMapper genreMapper;
    private final GenreRepository genreRepository;

//    public GenreResponse saveGenre(GenreRequest genreRequest) {
//        Genre genre = genreMapper.mapToEntity(genreRequest);
//        log.info("genre save");
//        genreRepository.save(genre);
//        System.out.println(genre+"alllooo");
//        log.info("genre saved");
//        return genreMapper.mapToResponse(genre);
//    }

    public GenreResponse saveGenre(GenreRequest genreRequest) {
        Genre genre = genreMapper.mapToEntity(genreRequest);
        genreRepository.save(genre);
//        System.out.println(genre.getName() + "genreSave");
        return genreMapper.mapToResponse(genre);
    }

    public GenreResponse findById(Long genreId){
        return genreMapper.mapToResponse(genreRepository.findById(genreId)
                .orElseThrow(() -> new RuntimeException(" Not found genre by id" + genreId)));
    }
}
