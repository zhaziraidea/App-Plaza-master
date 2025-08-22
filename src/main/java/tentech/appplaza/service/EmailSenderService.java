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
            return "Mail Sent Successfully";
        }
        catch (Exception e) {
            return "not working";
        }
    }

    @Override
    public String sendMailWithAttachment(MailSender mailSender) {
        return "";
    }

//    public void createPasswordResetTokenForUser(User user, String token) {
//        PasswordResetToken myToken = new PasswordResetToken(token, user);
//        passwordTokenRepository.save(myToken);
//    }


//    private SimpleMailMessage constructResetTokenEmail(
//            String contextPath, Locale locale, String token, User user) {
//        String url = contextPath + "/user/changePassword?token=" + token;
//        String message = messages.getMessage("message.resetPassword",
//                null, locale);
//        return constructEmail("Reset Password", message + " \r\n" + url, user);
//    }
//
//    private SimpleMailMessage constructEmail(String subject, String body,
//                                             User user) {
//        SimpleMailMessage email = new SimpleMailMessage();
//        email.setSubject(subject);
//        email.setText(body);
//        email.setTo(user.getEmail());
//        email.setFrom(env.getProperty("support.email"));
//        return email;
//    }
}
