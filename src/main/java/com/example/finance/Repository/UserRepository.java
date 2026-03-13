package com.example.finance.Repository;

import com.example.finance.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    /**
     * 根据用户名查询用户（Spring Data JPA 会根据方法名自动解析 SQL）
     * 等同于：select * from users where username = ?
     */
    Optional<User> findByUsername(String username);
}
