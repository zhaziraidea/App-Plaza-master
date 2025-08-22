package tentech.appplaza.service;

import tentech.appplaza.entity.MailSender;


public interface EmailService {

    String sendSimpleMail(MailSender mailSender);

//     Method
//     To send an email with attachment
    String sendMailWithAttachment(MailSender mailSender);
}
