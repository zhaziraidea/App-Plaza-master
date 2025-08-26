package tentech.appplaza.repository;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tentech.appplaza.entity.User;
import tentech.appplaza.entity.UserInfo;

import java.util.List;

@Repository
public interface UserInfoRepository extends JpaRepository<UserInfo, Long> {
    @Query("select userInfo from UserInfo userInfo where upper(userInfo.address) like concat('%', :text, '%') or " +
            "upper(userInfo.passport) like concat('%', :text, '%') ")
    List<UserInfo> searchAndPagination(@Param("text") String text, Pageable pageable);
}
