package tentech.appplaza.entity;

import jakarta.persistence.*;
import lombok.*;

import static jakarta.persistence.CascadeType.*;

@Entity
@Table(name = "users_info")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserInfo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String passport;
    private String address;
    private int cardNumber;

    @OneToOne(cascade = {REFRESH, DETACH, MERGE, PERSIST}, mappedBy = "userInfo")
    private User user;
}
