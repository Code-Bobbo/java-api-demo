# Java API Demo

这是一个基于Spring Boot的API示例项目，展示了如何构建一个具有统一响应格式、全局异常处理和基础CRUD功能的RESTful API。

## 项目特性

- ✅ 统一的API响应格式
- ✅ 全局异常处理
- ✅ 参数校验
- ✅ 基础CRUD操作
- ✅ 分页查询
- ✅ Swagger API文档
- ✅ 数据库集成（H2/MySQL）

## 技术栈

- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **Spring Validation**
- **H2 Database** (开发环境)
- **MySQL** (生产环境)
- **Lombok**
- **Swagger/OpenAPI 3**

## 项目结构

```
src/main/java/com/example/demo/
├── common/                 # 公共组件
│   ├── enums/             # 枚举类
│   │   └── ResultCode.java # 结果状态码
│   ├── exception/         # 异常处理
│   │   ├── BusinessException.java
│   │   └── GlobalExceptionHandler.java
│   └── result/            # 响应结果
│       └── Result.java    # 统一响应格式
├── config/                # 配置类
│   └── SwaggerConfig.java # Swagger配置
├── controller/            # 控制器
│   └── UserController.java
├── dto/                   # 数据传输对象
│   ├── UserCreateDTO.java
│   ├── UserUpdateDTO.java
│   └── UserQueryDTO.java
├── entity/                # 实体类
│   └── User.java
├── repository/            # 数据访问层
│   └── UserRepository.java
├── service/               # 服务层
│   ├── UserService.java
│   └── impl/
│       └── UserServiceImpl.java
└── ApiDemoApplication.java # 启动类
```

## 快速开始

### 1. 克隆项目

```bash
git clone <repository-url>
cd java-api-demo
```

### 2. 运行项目

```bash
# 使用Maven运行
mvn spring-boot:run

# 或者先编译再运行
mvn clean package
java -jar target/java-api-demo-1.0.0.jar
```

### 3. 访问应用

- **应用地址**: http://localhost:8080
- **Swagger文档**: http://localhost:8080/swagger-ui.html
- **H2控制台**: http://localhost:8080/h2-console (用户名: sa, 密码: 空)

## API接口

### 用户管理接口

| 方法 | 路径 | 描述 |
|------|------|------|
| POST | `/api/users` | 创建用户 |
| GET | `/api/users/{id}` | 根据ID获取用户 |
| PUT | `/api/users/{id}` | 更新用户 |
| DELETE | `/api/users/{id}` | 删除用户 |
| GET | `/api/users` | 分页查询用户 |
| GET | `/api/users/username/{username}` | 根据用户名获取用户 |

### 统一响应格式

```json
{
  "code": 200,
  "message": "操作成功",
  "data": {},
  "timestamp": "2023-12-01T10:30:00"
}
```

### 状态码说明

| 状态码 | 说明 |
|--------|------|
| 200 | 操作成功 |
| 400 | 请求参数错误 |
| 401 | 未授权 |
| 403 | 禁止访问 |
| 404 | 资源不存在 |
| 422 | 参数校验失败 |
| 500 | 服务器内部错误 |
| 1000+ | 业务错误码 |

## 使用示例

### 创建用户

```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "email": "test@example.com",
    "password": "123456",
    "realName": "测试用户",
    "phone": "13800138000"
  }'
```

### 查询用户列表

```bash
curl "http://localhost:8080/api/users?page=1&size=10&username=test"
```

### 更新用户

```bash
curl -X PUT http://localhost:8080/api/users/1 \
  -H "Content-Type: application/json" \
  -d '{
    "realName": "更新后的姓名",
    "phone": "13900139000"
  }'
```

## 数据库配置

### 开发环境（H2）

项目默认使用H2内存数据库，无需额外配置。

### 生产环境（MySQL）

1. 修改 `application.yml` 中的数据库配置：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/api_demo?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai
    driver-class-name: com.mysql.cj.jdbc.Driver
    username: your_username
    password: your_password
  jpa:
    properties:
      hibernate:
        dialect: org.hibernate.dialect.MySQL8Dialect
```

2. 创建数据库：

```sql
CREATE DATABASE api_demo CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

## 扩展开发

### 添加新的实体

1. 在 `entity` 包下创建实体类
2. 在 `repository` 包下创建Repository接口
3. 在 `service` 包下创建Service接口和实现类
4. 在 `controller` 包下创建Controller类
5. 创建相应的DTO类用于数据传输

### 自定义异常处理

在 `GlobalExceptionHandler` 中添加新的异常处理方法：

```java
@ExceptionHandler(YourCustomException.class)
@ResponseStatus(HttpStatus.BAD_REQUEST)
public Result<Object> handleYourCustomException(YourCustomException e) {
    log.error("自定义异常：{}", e.getMessage());
    return Result.error(e.getCode(), e.getMessage());
}
```

### 添加新的状态码

在 `ResultCode` 枚举中添加新的状态码：

```java
NEW_ERROR_CODE(2001, "新的错误描述");
```

## 注意事项

1. 密码在实际项目中应该进行加密存储
2. 生产环境建议关闭H2控制台和SQL日志
3. 根据实际需求调整分页大小限制
4. 建议添加接口访问频率限制
5. 考虑添加接口认证和授权机制

## 许可证

MIT License

