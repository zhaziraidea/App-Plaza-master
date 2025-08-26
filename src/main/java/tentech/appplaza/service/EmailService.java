package tentech.appplaza.service;

import tentech.appplaza.entity.MailSender;


public interface EmailService {

    String sendSimpleMail(MailSender mailSender);

    String sendMailWithAttachment(MailSender mailSender);
}
