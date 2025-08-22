package tentech.appplaza.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tentech.appplaza.entity.Application;

import java.util.List;
@Repository
public interface ApplicationRepository extends JpaRepository <Application, Long>{

    @Query("select app from Application app join app.userList user where user.id =:id")
    List<Application> getApplicationsByUserId(@Param("id") Long userId);

}
