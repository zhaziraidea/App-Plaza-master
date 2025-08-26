package tentech.appplaza.service;

import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import tentech.appplaza.entity.MailSender;


@Service
@RequiredArgsConstructor
public class EmailSenderService implements EmailService {

    private final JavaMailSender javaMailSender;

    @Override
    public String sendSimpleMail(MailSender mailSender) {
        try {
            SimpleMailMessage mailMessage = new SimpleMailMessage();
            mailMessage.setFrom("zhaziraidea@gmail.com");
            mailMessage.setTo(mailSender.getSendTo());
            mailMessage.setText(mailSender.getText());
            mailMessage.setSubject(mailSender.getSubject());
            javaMailSender.send(mailMessage);
            return "Mail sent successfully";
        }
        catch (Exception e) {
            return "Mail not sending";
        }
    }

    @Override
    public String sendMailWithAttachment(MailSender mailSender) {
        return "";
    }
}
