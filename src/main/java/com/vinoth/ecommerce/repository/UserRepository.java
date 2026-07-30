package com.vinoth.ecommerce.repository;

import com.vinoth.ecommerce.entity.User;
import org.hibernate.internal.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {


    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    List<User> findByNameContaining(String name);

    List<User> findByName(String name);

    void deleteByEmail(String email);
}
