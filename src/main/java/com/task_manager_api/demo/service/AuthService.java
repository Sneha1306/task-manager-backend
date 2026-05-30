package com.task_manager_api.demo.service;

import com.task_manager_api.demo.dto.AuthResponse;
import com.task_manager_api.demo.entity.User;
import com.task_manager_api.demo.repository.UserRepository;
import com.task_manager_api.demo.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    @Autowired
    private UserRepository userRepository;


    @Autowired
    private JwtUtil jwtUtil;

    public AuthResponse login(User user){
        AuthResponse response = new AuthResponse();

        User existing = userRepository.findByEmail(user.getEmail());

        if(existing!= null){
            if(user.getPassword().equals(existing.getPassword())){
                response.setMessage("login successful");
                response.setSuccess(true);
                response.setToken(jwtUtil.generateToken(user.getEmail()));
            }
            else{
                response.setMessage("Invalid credentials");
                response.setSuccess(false);
            }
        }
        else{
            response.setMessage("user doesn't existing... please register");
            response.setSuccess(false);
        }

        return response;
    }

    public AuthResponse register(User user){

        AuthResponse response = new AuthResponse();
        User existing = userRepository.findByEmail(user.getEmail());
        if(existing != null){
            response.setMessage("user already exists, please login");
            response.setSuccess(false);
        }
        else{
            userRepository.save(user);
            response.setMessage("register successful");
            response.setSuccess(true);
            response.setToken(jwtUtil.generateToken(user.getEmail()));
        }
        return response;
    }
}
