package com.ALC.user;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,String> {
    public Optional<User> findByTag(String tag);
    boolean existsByTag(String tag);
    boolean existsByName(String tag);
}
