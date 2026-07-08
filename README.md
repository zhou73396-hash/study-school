# 学生管理系统

Spring Boot 后端项目，支持学生 CRUD、用户认证、文件上传、Redis 缓存、接口文档。

## 技术栈

| 类别 | 技术 |
|------|------|
| 框架 | Spring Boot 4.0.6 |
| ORM | MyBatis 4.0.1 |
| 数据库 | MySQL |
| 缓存 | Redis |
| 认证 | JWT (jjwt 0.12.6) + BCrypt |
| 接口文档 | Springdoc OpenAPI (Swagger) |
| 参数校验 | Jakarta Validation |
| 测试 | JUnit 5 + Mockito |
| 工具 | Lombok、Jackson |
| Java | JDK 17 |

## 功能

### 学生管理
- 新增、修改、删除、按 ID 查询、查询全部
- 分页查询（支持自定义每页条数）
- 按姓名模糊搜索 + 按分数范围筛选
- 分数统计（总数、平均分、最高分、最低分、及格人数）

### 用户认证
- 用户注册（BCrypt 密码加密存储）
- 用户登录（JWT token，2 小时有效）
- 登录拦截器（/students/** 和 /files/** 需要 token）

### 文件上传
- 单文件上传，支持 jpg / png / pdf / gif
- 文件大小限制 10MB
- 时间戳防重名

### Redis 缓存
- 学生按 ID 查询缓存（5 分钟过期）
- 修改/删除学生时自动清理缓存

### 工程化
- 统一返回格式 `{code, message, data}`
- 全局异常处理
- 参数校验（@NotBlank / @Min / @Max / @Email）
- DTO 与 Entity 分离
- Dev / Prod 多环境配置
- 单元测试（Mockito）
- Swagger 接口文档

## 数据库表

### student

| 列名 | 类型 | 说明 |
|------|------|------|
| id | bigint | 主键，自增 |
| name | varchar(50) | 学生姓名 |
| score | int | 分数（0-100） |
| email | varchar(100) | 邮箱 |
| create_time | datetime | 创建时间，默认当前时间 |

### users

| 列名 | 类型 | 说明 |
|------|------|------|
| id | bigint | 主键，自增 |
| username | varchar(50) | 用户名，唯一 |
| password | varchar(255) | 密码（BCrypt 密文） |
| create_time | datetime | 创建时间，默认当前时间 |

## 建表 SQL

```sql
CREATE DATABASE IF NOT EXISTS study_db DEFAULT CHARSET utf8mb4;
USE study_db;

CREATE TABLE student (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    score INT,
    email VARCHAR(100),
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP
);
```

## 接口列表

### 学生管理（需要 token）

| 方法 | 路径 | 说明 |
|------|------|------|
| GET | /students | 查询全部 |
| GET | /students/{id} | 按 ID 查询 |
| POST | /students/add | 新增学生 |
| PUT | /students/{id} | 修改学生 |
| DELETE | /students/{id} | 删除学生 |
| GET | /students/page?page=1&size=10 | 分页查询 |
| GET | /students/search?name=张&minScore=60&maxScore=90 | 模糊搜索 |
| GET | /students/statistics | 分数统计 |

### 用户认证（公开）

| 方法 | 路径 | 说明 |
|------|------|------|
| POST | /users/register | 用户注册 |
| POST | /users/login | 用户登录，返回 JWT token |

### 文件上传（需要 token）

| 方法 | 路径 | 说明 |
|------|------|------|
| POST | /files/upload | 上传文件（form-data，key=file） |

### Redis 测试

| 方法 | 路径 | 说明 |
|------|------|------|
| POST | /redis/set?key=xxx&value=xxx | 写入 Redis |
| GET | /redis/get?key=xxx | 读取 Redis |

### 接口文档

启动项目后访问：**http://localhost:8080/swagger-ui.html**

右上角 Authorize 贴 token 后可直接在页面上测试所有接口。

## 如何使用 token

1. 注册：`POST /users/register` → `{"username":"test","password":"123456"}`
2. 登录：`POST /users/login` → 返回 `{"data":"eyJhbGci..."}`
3. 后续请求 Header 中携带：`Authorization: Bearer <token>`

测试账号：`test2 / 123456`

## 如何运行

### 前置要求

- JDK 17
- MySQL 8.x（本地运行，默认端口 3306）
- Redis（本地运行，默认端口 6379）

### IDEA 运行

1. 克隆项目，用 IDEA 打开
2. 修改 `application-dev.properties` 里的数据库用户名密码
3. 确保 MySQL 和 Redis 已启动
4. 运行 `StudySchoolApplication.java`
5. 访问 http://localhost:8080/swagger-ui.html

### jar 打包运行

```bash
mvn clean package -DskipTests
java -jar target/study-school-0.0.1-SNAPSHOT.jar
```

## 项目结构

```
src/main/java/com/studyschool/
├── common/          # 统一返回、异常处理
├── config/          # SecurityConfig、WebConfig、SwaggerConfig
├── controller/      # StudentController、UserController、FileController、RedisController
├── dto/             # 前端入参 DTO
├── entity/          # Student、User 实体
├── interceptor/     # LoginInterceptor
├── mapper/          # MyBatis Mapper 接口
├── service/         # StudentService、UserService
└── util/            # JwtUtil
```

## 认证链路

```
注册 → BCrypt.encode → Mapper 存密文
登录 → BCrypt.matches 比对 → JwtUtil.generateToken → 返回 token
访问 /students → WebConfig 拦 → LoginInterceptor 取 header → validateToken → 放行/401
BCrypt 管密码，JWT SECRET 管 token——两把钥匙，互不干扰
```
