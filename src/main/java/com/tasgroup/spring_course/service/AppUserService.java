package com.tasgroup.spring_course.service;

import com.tasgroup.spring_course.controller.model.GetAppUserResponse;
import com.tasgroup.spring_course.controller.model.RegisterRequest;
import com.tasgroup.spring_course.controller.model.RegisterResponse;
import com.tasgroup.spring_course.exception.MyAppException;
import com.tasgroup.spring_course.repository.AppUsersRepository;
import com.tasgroup.spring_course.repository.model.AppUserEntity;
import com.tasgroup.spring_course.service.mapper.AppUserMapper;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AppUserService {

    private final AppUsersRepository appUsersRepository;
    private final PasswordEncoder passwordEncoder;
    private final AppUserMapper appUserMapper;

    public AppUserService(
            AppUsersRepository appUsersRepository,
            PasswordEncoder passwordEncoder,
            AppUserMapper appUserMapper) {


        this.appUsersRepository = appUsersRepository;
        this.passwordEncoder = passwordEncoder;
        this.appUserMapper = appUserMapper;
    }

    @Transactional
    public RegisterResponse register(RegisterRequest request) {

        if (appUsersRepository.existsByUsername(request.getUsername())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Username già utilizzato"
            );
        }

        AppUserEntity user = new AppUserEntity();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole("USER");

        AppUserEntity savedUser = appUsersRepository.save(user);

        RegisterResponse response = new RegisterResponse();
        response.setUsername(savedUser.getUsername());
        response.setRole(savedUser.getRole());
        response.setEnabled(savedUser.isEnabled());

        return response;
    }

    public GetAppUserResponse getAppUser(String username) {
        AppUserEntity appUserEntity = appUsersRepository.findByUsername(username).orElseThrow(
                () -> new MyAppException("Errore non previsto nel recupero dei dati", HttpStatus.INTERNAL_SERVER_ERROR)
        );

        return appUserMapper.entityToResponse(appUserEntity);
    }
}
