注意dao层表示的是数据访问层
dto表示的DTO 则是为了在客户端（前端）和服务器（后端）之间传递数据而设计的简单 Java 对象。
它通常只包含需要传输的字段，不包含业务逻辑，也不直接对应数据库表。
DTO 是一种用于在应用程序之间传递数据的方式。
DTO 的主要作用是封装数据，并只返回必要的数据，而不返回数据库中的所有数据。
dto封装请求数据，封装响应数据以及解耦内部实体与外部接口

@Repository：Spring 注解，标识该类是数据访问层组件，会被 Spring 扫描并纳入容器管理。同时它还会将持久层异常转换为 Spring 的数据访问异常。
接口继承 JpaRepository：提供分页、排序、CRUD 等方法。泛型 <User, Long> 表示操作 User 实体，主键类型为 Long。
方法 findByUsername：Spring Data JPA 的方法命名规则，自动实现查询。Optional 是 Java 8 引入的容器，避免空指针。
@Service：Spring 注解，标识业务逻辑层组件，与 @Component 类似，但语义更明确。
@Autowired：Spring 依赖注入注解，自动将匹配的 Bean 注入到该字段。可以写在字段上、构造器上或 Setter 方法上。

@RestController：等同于 @Controller + @ResponseBody，表示该控制器中所有方法的返回值都会直接写入 HTTP 响应体（JSON 格式），而不经过视图解析器。
@RequestMapping("/api/auth")：映射请求路径，类级别，所有方法都会加上这个前缀。
@PostMapping("/login")：快捷注解，等价于 @RequestMapping(value = "/login", method = RequestMethod.POST)，表示处理 POST 请求。
@RequestBody：将 HTTP 请求体中的 JSON 数据绑定到方法参数上，Spring 会自动进行反序列化。
@CrossOrigin：解决跨域问题，允许指定来源的前端访问该控制器。
Dashboard
快捷键：Ctrl+C 停止服务器，我们接下来要编写登录页面。