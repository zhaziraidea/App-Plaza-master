package tentech.appplaza.model.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Builder
public class UserInfoResponse {
    private Long id;
    private String passport;
    private String address;
    private int cardNumber;
}
