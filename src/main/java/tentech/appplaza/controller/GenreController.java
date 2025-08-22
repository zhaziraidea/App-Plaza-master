package tentech.appplaza.controller;


import io.swagger.v3.oas.annotations.parameters.RequestBody;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tentech.appplaza.model.dto.GenreRequest;
import tentech.appplaza.model.dto.GenreResponse;
import tentech.appplaza.service.GenreService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/genre")
public class GenreController {
    private final GenreService genreService;

    @PostMapping("/save")
    public GenreResponse save(@RequestBody GenreRequest genreRequest) {
        return genreService.saveGenre(genreRequest);
    }
}
