package tentech.appplaza.mapper;

import org.springframework.stereotype.Component;
import tentech.appplaza.entity.UserInfo;
import tentech.appplaza.model.dto.UserInfoRequest;
import tentech.appplaza.model.dto.UserInfoResponse;
import java.util.ArrayList;
import java.util.List;

@Component
public class UserInfoMapper {
    public UserInfoResponse mapToResponse(UserInfo userInfo){
        return UserInfoResponse.builder()
                .id(userInfo.getId())
                .address(userInfo.getAddress())
                .passport(userInfo.getPassport())
                .cardNumber(userInfo.getCardNumber())
                .build();
    }

    public UserInfo mapToEntity(UserInfoRequest userInfoRequest){
        return UserInfo.builder()
                .address(userInfoRequest.getAddress())
                .passport(userInfoRequest.getPassport())
                .cardNumber(userInfoRequest.getCardNumber())
                .build();
    }

    public List<UserInfoResponse> mapToList(List<UserInfo> userInfos){
        List<UserInfoResponse> userInfoResponses = new ArrayList<>();
        for (UserInfo userInfo : userInfos){
            userInfoResponses.add(mapToResponse(userInfo));
        }
        return userInfoResponses;
    }
}
