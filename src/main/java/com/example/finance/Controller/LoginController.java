package com.example.finance.Controller;

import com.example.finance.Dto.LoginRequest;
import com.example.finance.Dto.LoginResponse;
import com.example.finance.Entity.User;
import com.example.finance.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController  // 组合注解：@Controller + @ResponseBody，表示该类所有方法返回的对象自动序列化为 JSON
@RequestMapping("/api/user")  // 设置请求的基础路径，所有方法都会映射到 /api/login 下
@CrossOrigin(origins = "http://localhost:5173")  // 允许跨域，指定允许的前端地址
public class LoginController {
    @Autowired
    private UserService userService;

    /**
     * 处理 POST 登录请求
     * @param loginRequest 请求体中的 JSON 数据，自动转换为 LoginRequest 对象
     * @return LoginResponse 对象，自动转为 JSON 返回
     */
    @PostMapping("/login")  // 处理 HTTP POST 请求，路径为 /api/auth/login
    public LoginResponse login(@RequestBody LoginRequest loginRequest) {
        // 从请求对象中获取用户名和密码
        String username = loginRequest.getUsername();
        String password = loginRequest.getPassword();

        // 调用 service 进行验证
        boolean authenticated = userService.authenticate(username, password);
        if (authenticated) {
            // 验证成功，获取用户信息
            Optional<User> userOpt = userService.findByUsername(username);
            User user = userOpt.get(); // 前面已确认存在
            return LoginResponse.success(user.getId(), user.getUsername());
        } else {
            // 验证失败
            return LoginResponse.failure("用户名或密码错误");
        }
    }
}
