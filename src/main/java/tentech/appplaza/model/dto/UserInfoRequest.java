package tentech.appplaza.model.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class UserInfoRequest {
    private String passport;
    private String address;
    private int cardNumber;
}
