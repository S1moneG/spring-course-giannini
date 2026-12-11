package com.tasgroup.spring_course.repository;

import com.tasgroup.spring_course.repository.model.AppUserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AppUsersRepository extends JpaRepository<AppUserEntity, Long> {
    Optional<AppUserEntity> findByUsername(String username);

    boolean existsByUsername(String username);
}
