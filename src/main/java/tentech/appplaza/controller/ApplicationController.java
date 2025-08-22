package tentech.appplaza.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tentech.appplaza.model.dto.ApplicationRequest;
import tentech.appplaza.model.dto.ApplicationResponse;
import tentech.appplaza.service.ApplicationService;

import java.security.Principal;
import java.util.List;


@RestController
@RequestMapping("/api/app")
public class ApplicationController {
    private final ApplicationService applicationService;

    @Autowired
    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }


    @PostMapping("/save")
    public ApplicationResponse save(@RequestBody ApplicationRequest applicationRequest){
        return applicationService.saveApp(applicationRequest);
    }

    @GetMapping("/findById/{id}")
    public ApplicationResponse findById(@PathVariable ("id") Long id){
        return applicationService.findById(id);
    }

//    @GetMapping("/findAll")
//    public List<ApplicationResponse> findAll(){
//        return applicationService.findAll();
//    }

    @DeleteMapping("deleteById/{id}")
    public String deleteById(@PathVariable("id") Long id){
        applicationService.deleteById(id);
        return "Application by id " + id + " successfully deleted";
    }

    @PutMapping("/updateById/{id}")
    public ApplicationResponse updateById(@RequestBody ApplicationRequest applicationRequest, @PathVariable("id") Long id){
        return applicationService.updateById(id, applicationRequest);
    }

    @PostMapping("/download/{id}")
    public List<ApplicationResponse> download(@PathVariable("id") Long appId, Principal principal){
        return applicationService.downloadApp(appId, principal.getName());
    }


}
