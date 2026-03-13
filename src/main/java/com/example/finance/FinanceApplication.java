package com.example.finance;

import com.example.finance.Entity.User;
import com.example.finance.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDateTime;


@SpringBootApplication
public class FinanceApplication {

    @Autowired
    private UserRepository userRepository;  // 注意这里是实例变量，通过 @Autowired 注入

    public static void main(String[] args) {
        SpringApplication.run(FinanceApplication.class, args);
    }

    @Bean
    public CommandLineRunner initData() {
        return args -> {
            // 现在可以调用实例方法了
            if (userRepository.count() == 0) {
                User user = new User();
                user.setUsername("admin");
                user.setPassword("123456");
                user.setEmail("a@example.com");
                user.setCreateTime(LocalDateTime.now());
                userRepository.save(user);
                System.out.println("用户信息保存成功！");
            }
        };
    }
}