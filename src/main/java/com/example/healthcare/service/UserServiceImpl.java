package com.example.healthcare.service;

import com.example.healthcare.dto.LoginRequestDTO;
import com.example.healthcare.dto.LoginResponseDTO;
import com.example.healthcare.dto.UserRequestDTO;
import com.example.healthcare.dto.UserResponseDTO;
import com.example.healthcare.entity.User;
import com.example.healthcare.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.example.healthcare.config.JwtUtil;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    private final JwtUtil jwtUtil;


    public UserServiceImpl(UserRepository userRepository,
                            JwtUtil jwtUtil){
        this.userRepository=userRepository;
        this.jwtUtil=jwtUtil;
    }

    @Override
    public List<UserResponseDTO> getAllUsers(){
        List<User> users=userRepository.findAll();
        return users.stream().map(this::toDTO).toList();
    }

    @Override
    public UserResponseDTO getUserById(long userId){
        User user=userRepository.findById(userId)
                .orElseThrow(()->new IllegalArgumentException("User Doesn't exist"));

        return toDTO(user);
    }

    @Override
    public UserResponseDTO createUser(UserRequestDTO request){
        User user=new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());
        return toDTO(userRepository.save(user));
    }

    @Override
    public UserResponseDTO updateUser(long userId, UserRequestDTO request) {
        User existingUser=userRepository.findById(userId)
                .orElseThrow(()->new IllegalArgumentException("User Doesn't exist"));
        existingUser.setEmail(request.getEmail());
        existingUser.setRole(request.getRole());
        return toDTO(userRepository.save(existingUser));
    }

    @Override
    public void deleteUser(long userId){
        User existingUser=userRepository.findById(userId)
                .orElseThrow(()->new IllegalArgumentException("User doesn't Exist"));
        userRepository.delete(existingUser);
    }

    @Override
    public LoginResponseDTO login(LoginRequestDTO request){
        Optional<User> userOptional=userRepository.findByEmail(request.getEmail());
        if(userOptional.isEmpty()){
            throw new IllegalArgumentException("Invalid email or password");
        }
        User user=userOptional.get();
        if(!passwordEncoder.matches(request.getPassword(), user.getPassword())){
            throw new IllegalArgumentException("Invalid email or password");
        }
        String token=jwtUtil.generateToken(user.getEmail(), user.getRole());
        String refreshToken=jwtUtil.generateRefreshToken(user.getEmail(),user.getRole());

        LoginResponseDTO response=new LoginResponseDTO();
        response.setUserId(user.getUserId());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole());
        response.setToken(token);
        response.setRefreshToken(refreshToken);

        return response;
    }

    public String refreshAccessToken(String refreshToken){
        if(!jwtUtil.isRefreshTokenValid(refreshToken)){
            throw new IllegalArgumentException("Invalid or Expired refresh token");
        }
        String email= jwtUtil.extractEmail(refreshToken);
        User user = userRepository.findByEmail(email)
                .orElseThrow(()->new IllegalArgumentException("User no longer exist"));
        return jwtUtil.generateToken(user.getEmail(), user.getRole());
    }

    private UserResponseDTO toDTO(User user)
    {
        UserResponseDTO response=new UserResponseDTO();
        response.setUserId(user.getUserId());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole());
        return response;
    }
}