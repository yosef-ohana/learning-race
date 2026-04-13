package com.example.learningrace.config;

import com.example.learningrace.entity.UserEntity;
import com.example.learningrace.enums.UserRole;
import com.example.learningrace.persist.Persist;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

//@Component
public class TestDataConfig {

    private final Persist persist;

    public TestDataConfig(Persist persist) {
        this.persist = persist;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void seedTeacherUser() {
        UserEntity existingTeacher = persist.findTeacherByLogin("teacher");

        if (existingTeacher != null) {
            return;
        }

        UserEntity teacher = new UserEntity();
        teacher.setRole(UserRole.TEACHER);
        teacher.setDisplayName("Test Teacher");
        teacher.setLoginName("teacher");
        teacher.setPasswordHash("1234");
        teacher.setToken(null);
        teacher.setActive(true);
        teacher.setCreatedAt(LocalDateTime.now());

        persist.saveUser(teacher);
    }
}