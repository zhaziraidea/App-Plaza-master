package tentech.appplaza.model.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
public class MailSenderResponse {
    private Long id;
    private String sendTo;
    private String subject;
    private String text;
    private LocalDate createDate;
}
