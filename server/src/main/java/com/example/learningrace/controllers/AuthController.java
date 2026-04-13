package com.example.learningrace.controllers;

import com.example.learningrace.entity.UserEntity;
import com.example.learningrace.persist.Persist;
import com.example.learningrace.responses.AuthResponse;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
public class AuthController {

    private final Persist persist;

    public AuthController(Persist persist) {
        this.persist = persist;
    }

    @RequestMapping(value = "/teacher-login", method = RequestMethod.POST)
    public AuthResponse teacherLogin(
            @RequestParam String usernameOrEmail,
            @RequestParam String password
    ) {
        AuthResponse response = new AuthResponse();

        UserEntity teacher = persist.findTeacherByLogin(usernameOrEmail);

        if (teacher == null) {
            response.setSuccess(false);
            response.setToken(null);
            response.setTeacherName(null);
            response.setMessage("teacher not found");
            return response;
        }

        if (teacher.getPasswordHash() == null || !teacher.getPasswordHash().equals(password)) {
            response.setSuccess(false);
            response.setToken(null);
            response.setTeacherName(null);
            response.setMessage("invalid password");
            return response;
        }

        String token = UUID.randomUUID().toString();
        persist.updateUserToken(teacher.getId(), token);

        response.setSuccess(true);
        response.setToken(token);
        response.setTeacherName(teacher.getDisplayName());
        response.setMessage("login success");
        return response;
    }
}