package tentech.appplaza.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tentech.appplaza.entity.MailSender;
import tentech.appplaza.service.EmailSenderService;
import tentech.appplaza.service.UserService;

@RestController
@RequestMapping("/api/email")
public class EmailController {
    @Autowired
    private EmailSenderService emailSenderService;
    private UserService userService;

    @PostMapping("/sendMail")
    public String sendMail(@RequestBody MailSender mailSender){
        return emailSenderService.sendSimpleMail(mailSender);
    }
}
