package org.example.ehealth.service;

import lombok.extern.slf4j.Slf4j;
import org.example.ehealth.component.JwtUtils;
import org.example.ehealth.dto.request.UserRequest;
import org.example.ehealth.dto.response.TokenResponse;
import org.example.ehealth.dto.response.UserResponse;
import org.example.ehealth.entities.Roles;
import org.example.ehealth.entities.Users;
import org.example.ehealth.enums.RolesEnums;
import org.example.ehealth.exception.AppException;
import org.example.ehealth.exception.ErrorCode;
import org.example.ehealth.mapper.UserMapper;
import org.example.ehealth.reponsitory.RolesRepository;
import org.example.ehealth.reponsitory.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class UsersService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private RolesRepository rolesRepository;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private AuthenticationService authenticationService;

    public Users creatUsers(UserRequest userRequest) {
        Users user = userMapper.toUsers(userRequest);
        user.setPassword(passwordEncoder.encode(userRequest.getPassword()));
        Roles roles = rolesRepository.findByName(userRequest.getRole());
        user.setRoles(roles);
        return userRepository.save(user);
    };

    public Users updateUsers(Long id, UserRequest userRequest)  {
        Users user = userRepository.findById(id).orElseThrow(
                () -> new AppException(ErrorCode.USER_NOT_FOUND)
        );
        if(userRequest.getUsername()!=null) user.setUsername(userRequest.getUsername());
        if(userRequest.getUsername()!=null) user.setPhone(userRequest.getPhone());
        if(userRequest.getUsername()!=null) user.setEmail(userRequest.getEmail());
        if(userRequest.getUsername()!=null) user.setPassword(passwordEncoder.encode(userRequest.getPassword()));
        user = userRepository.save(user);
        return user;
    }

    public TokenResponse loginUser(UserRequest userRequest) {
        var users = userRepository.findByEmail(userRequest.getEmail())
                .orElseThrow(()-> new AppException(ErrorCode.USER_NOT_FOUND));

        if(!passwordEncoder.matches(userRequest.getPassword(), users.getPassword())) {
            throw new AppException(ErrorCode.UNAUTHENTICATED);
        }
        return TokenResponse.builder()
                .token(authenticationService.generateToken(users))
                .refreshToken(authenticationService.generateRefreshToken(users))
                .build();
    }
    public UserResponse getUser(Long id) {
        Users users=userRepository.findById(id).orElseThrow(
                () -> new AppException(ErrorCode.USER_NOT_FOUND)
        );
        return userMapper.toUserResponse(users);
    }
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream()
                .map(userMapper::toUserResponse)
                .collect(Collectors.toList());
    }
    public void deleteUser(Long id){
        Users users=userRepository.findById(id).orElseThrow(
                () -> new AppException(ErrorCode.USER_NOT_FOUND)
        );
        userRepository.delete(users);
    }
}
