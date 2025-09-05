package com.excelr.service.impl;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.excelr.entity.User;
import com.excelr.repository.UserRepository;
import com.excelr.service.UserService;
@Service
public class UserServiceImpl implements UserService {
    @Autowired private UserRepository repo;
    public User registerUser(User user){ return repo.save(user); }
    public User loginUser(String email,String pwd){
        List<User> users = repo.findByEmailAndPwd(email,pwd);
        return users.isEmpty()?null:users.get(0);
    }
    public boolean isEmailAlreadyRegistered(String email){
        return !repo.findByEmail(email).isEmpty();
    }
}