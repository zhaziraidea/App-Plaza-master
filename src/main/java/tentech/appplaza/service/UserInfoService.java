package tentech.appplaza.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import tentech.appplaza.entity.UserInfo;
import tentech.appplaza.mapper.UserInfoMapper;
import tentech.appplaza.model.dto.UserInfoRequest;
import tentech.appplaza.model.dto.UserInfoResponse;
import tentech.appplaza.repository.UserInfoRepository;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserInfoService {

    private final UserInfoMapper userInfoMapper;
    private final UserInfoRepository userInfoRepository;

    public UserInfoResponse saveUserInfo(UserInfoRequest userInfoRequest){
        UserInfo userInfo = userInfoMapper.mapToEntity(userInfoRequest);
        userInfoRepository.save(userInfo);
        return userInfoMapper.mapToResponse(userInfo);
    }

    public UserInfoResponse findById(Long id) {
        return userInfoMapper.mapToResponse(userInfoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(" Not found genre by id" + id)));
    }

    public List<UserInfoResponse> findAll() {
        List<UserInfo> userInfos = userInfoRepository.findAll();
        return userInfoMapper.mapToList(userInfos);
    }

    public void deleteById(Long id) {
        userInfoRepository.deleteById(id);
    }

    public List<UserInfoResponse> searchAndPagination(String text, int page, int size) {
        String name = text == null ? "" : text;
        Pageable pageable = PageRequest.of(page - 1, size);
        List<UserInfo> userInfos = userInfoRepository.searchAndPagination(name.toUpperCase(), pageable);
        List<UserInfoResponse> responses = new ArrayList<>();
        for (UserInfo userInfo : userInfos) {
            responses.add(userInfoMapper.mapToResponse(userInfo));
        }
        return responses;
    }
}
