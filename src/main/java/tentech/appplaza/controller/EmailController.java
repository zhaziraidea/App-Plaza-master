package tentech.appplaza.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tentech.appplaza.entity.MailSender;
import tentech.appplaza.service.EmailSenderService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/email")
public class EmailController {

    private final EmailSenderService emailSenderService;

    @PostMapping("/sendMail")
    public String sendMail(@RequestBody MailSender mailSender){
        return emailSenderService.sendSimpleMail(mailSender);
    }
}
