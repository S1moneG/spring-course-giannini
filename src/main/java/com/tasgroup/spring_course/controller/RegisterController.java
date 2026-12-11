package com.tasgroup.spring_course.controller;

import com.tasgroup.spring_course.controller.Interfaces.RegisterApi;
import com.tasgroup.spring_course.controller.model.GetAppUserResponse;
import com.tasgroup.spring_course.controller.model.RegisterRequest;
import com.tasgroup.spring_course.controller.model.RegisterResponse;
import com.tasgroup.spring_course.repository.model.AppUserEntity;
import com.tasgroup.spring_course.service.AppUserService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "User Endpoints", description = "Endpoint dedicati alla gestione degli users")
public class RegisterController implements RegisterApi {

    private final AppUserService registrationService;

    public RegisterController(AppUserService registrationService) {
        this.registrationService = registrationService;
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(@Valid @RequestBody RegisterRequest request) {

        RegisterResponse response = registrationService.register(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/me")
    public ResponseEntity<GetAppUserResponse> me(Authentication authentication) {

        GetAppUserResponse response = registrationService.getAppUser(authentication.getName());

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }
}
