package tentech.appplaza.controller;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tentech.appplaza.model.dto.GenreRequest;
import tentech.appplaza.model.dto.GenreResponse;
import tentech.appplaza.service.GenreService;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/genre")
public class GenreController {

    private final GenreService genreService;

    @PostMapping("/save")
    public GenreResponse save(@RequestBody GenreRequest genreRequest) {
        return genreService.saveGenre(genreRequest);
    }

    @GetMapping("/findById/{id}")
    public GenreResponse findById(@PathVariable("id") Long id){
        return genreService.findById(id);
    }

    @GetMapping("/findAll")
    public List<GenreResponse> findAll(){
        return genreService.findAll();
    }

}
