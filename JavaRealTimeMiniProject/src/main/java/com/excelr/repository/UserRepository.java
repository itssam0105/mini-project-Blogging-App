package com.excelr.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.excelr.entity.User;
public interface UserRepository extends JpaRepository<User,Integer>{
    List<User> findByEmailAndPwd(String email,String pwd);
    List<User> findByEmail(String email);
}