package tentech.appplaza.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "mail_senders")
@Getter
@Setter
public class MailSender {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String sendTo;
    private String subject;
    private String text;
    private LocalDate createDate;
}
