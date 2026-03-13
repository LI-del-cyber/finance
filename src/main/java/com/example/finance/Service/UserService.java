package com.example.finance.Service;

import com.example.finance.Entity.User;
import com.example.finance.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    @Autowired  // 自动注入 UserRepository 实例
    private UserRepository userRepository;
    /**
     * 用户登录验证
     * @param username 用户名
     * @param password 密码（明文，实际应用中应加密比对）
     * @return true 表示验证通过，false 表示失败
     */
    public boolean authenticate(String username, String password) {
        // 调用 repository 方法查询用户
        Optional<User> userOpt = userRepository.findByUsername(username);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            // 这里简单比较明文密码，实际项目应使用 BCrypt 等加密算法比对
            return user.getPassword().equals(password);
        }
        return false; // 用户不存在
    }

    /**
     * 根据用户名查找用户
     * @param username 用户名
     * @return Optional 包装的用户对象
     */
    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

}
