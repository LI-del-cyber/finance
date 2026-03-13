package com.example.finance.Entity;


import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 用户实体类，对应数据库中的 users 表
 */
@Data  // Lombok 注解，自动生成 getter/setter/toString/equals/hashCode 等方法
@Entity  // 表明这是一个 JPA 实体类
@Table(name = "users")  // 指定映射的表名，若不指定则使用类名作为表名
public class User {

    @Id  // 标明该字段是主键
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // 主键生成策略，IDENTITY 表示使用数据库自增
    private Long id;

    @Column(nullable = false, unique = true)  // 映射到数据库列，nullable=false 表示非空，unique=true 表示值唯一
    private String username;

    @Column(nullable = false)  // 密码字段，非空
    private String password;  // 注意：实际开发中应存储加密后的密码

    private String email;  // 邮箱，不加 @Column 注解则使用默认映射（列名同属性名）

    @Column(name = "create_time")  // 指定数据库列名为 create_time
    private LocalDateTime createTime;  // 创建时间
}